# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Full-stack Point of Sale (POS) / ERP system for a liquor store (licorería) in Piura, Peru. Three components: Spring Boot backend, React frontend, and Android app (Kotlin + Jetpack Compose).

## Commands

### Backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run                    # Start development server (port 8080)
mvn clean package                      # Build JAR
mvn clean install -DskipTests          # Build without tests
mvn test                               # Run all tests
mvn test -Dtest=ClassName              # Run specific test class
java -jar target/licoreria-backend-1.0.0.jar  # Run production JAR
```

### Frontend (React + Vite)
```bash
cd frontend
npm install                            # Install dependencies
npm run dev                            # Start dev server (port 5173)
npm run build                          # TypeScript check + production build
npm run lint                           # ESLint (--max-warnings 0, strict)
npm run preview                        # Preview production build
```

### Database
```bash
cd database
psql -U postgres -f setup.sql          # One-time DB setup
```
Flyway runs migrations automatically on backend startup (`db/migration/V1__` through `V5__`).

## Architecture

### Backend (Java 17, Spring Boot 3.2.5)
Strict layered architecture: `Controller → Service → Repository → Entity`

**Package:** `com.licoreria`

- **Controllers** return `ApiResponse<T>` wrapper: `{ success, data, message }`
- **Security:** JWT stateless auth, BCrypt passwords, roles: `ADMIN` / `VENDEDOR`
- **CORS:** Allows `localhost:3000`, `localhost:5173`, `localhost:8080`
- **Migrations:** Flyway (`backend/src/main/resources/db/migration/`)
- **API docs:** Swagger at `http://localhost:8080/swagger-ui.html`
- **JPA:** `ddl-auto=validate` — schema changes must go through Flyway migrations, not entity modifications alone

Key services with significant business logic: `VentaService` (~21KB), `ReporteService` (~17KB), `InventarioService` (~13KB), `FacturacionService` (~SUNAT e-billing integration).

### Frontend (React 18, TypeScript, Vite)
No Redux — uses **React Context API** for state management. No UI component library — custom components with **Tailwind CSS**.

```
src/
├── pages/         # Full-page route components
├── components/
│   ├── layout/    # Header, Sidebar, MainLayout
│   ├── ui/        # Reusable primitives
│   └── settings/  # Settings-specific components
├── context/       # Auth and app state contexts
└── api/           # API client and service functions
```

Router: React Router v6 with protected routes in `App.tsx`.

### Database (PostgreSQL 15)
- **DB name:** `licoreria_db`
- **Default credentials:** `postgres` / `123456` (see `application.properties`)
- **Default app user:** `licoreria_user` / `licoreria_pass`

Core tables: `usuarios`, `productos`, `categorias`, `clientes`, `ventas`, `detalle_ventas`, `comprobantes_electronicos`, `movimientos_inventario`, `proveedores`, `compras`

Payment methods (V5 migration): `Efectivo`, `Tarjeta`, `Transferencia`, `Mixto`, `Yape`, `Plin`

### Default Login
- Username: `admin` | Password: `Admin123!`

## Key Configuration

**`backend/src/main/resources/application.properties`** — DB connection, JWT secrets, SUNAT OSE integration, CORS origins.

SUNAT electronic billing (`FacturacionService`, `SunatService`) is configured for sandbox (`ambiente=pruebas`). Production credentials go in `sunat.ose.usuario` / `sunat.ose.password`.

**JWT:** 1-hour access tokens, 24-hour refresh tokens. Secret key is set in `jwt.secret` property.

## Key Frontend Modules (Sprint 3 improvements)

### POS (`src/pages/POS.tsx`)
- Category chips bar for quick product browsing — fetches `fetchProductos({ categoriaId })` on click
- Product grid shows when category selected or search active (2+ chars); Enter key adds first result
- Cart table with inline editable quantity inputs
- Discount field (percentage or fixed amount)
- MIXTO payment: two-method split with second amount auto-calculated
- Post-sale panel: shows success summary + inline Boleta/Factura emission modals

### Inventory (`src/pages/Inventory.tsx`)
- **Tabs**: Alertas | Movimientos
- **KPI cards** at top: stock-bajo count, expiring count, total alerts, status
- **Alertas tab**: stock-bajo table with per-row `Ajustar` button + StockBar visual; vencimiento table with urgent/warning badges
- **Movimientos tab**: filters (tipo, date range, product search) + server-side pagination (15/page)
- **Modal Movimiento Manual**: for ENTRADA/SALIDA/AJUSTE with motivo field
- `handleDescargarReporte` is defined inside the component (scope note)

### Ventas (`src/pages/Ventas.tsx`)
- Date preset buttons (Hoy / 7d / 30d / 90d / Personalizado) — fetch triggered on preset change
- Client-side filters by `formaPago` and `estado` applied on fetched page
- Stats row: total amount, transaction count, average ticket (based on filtered data)
- Server-side pagination with page number buttons
- All modals show venta number + total in header for context

## Testing
- Postman collection: `LICORERIA_BACKEND.postman_collection.json` + environment file at repo root
- Quick test guide: `PRUEBAS_RAPIDAS.md`
- No frontend test framework configured
