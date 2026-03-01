import { NavLink } from 'react-router-dom';
import { LayoutDashboard, Beer, Package, Tag, BarChart, ShoppingCart, FileText, Settings, Users } from 'lucide-react';
import { clsx } from 'clsx';

interface SidebarProps {
    isOpen: boolean;
    onClose: () => void;
}

const NAV_ITEMS = [
    { label: 'Dashboard', path: '/dashboard', icon: LayoutDashboard },
    { label: 'Punto de Venta', path: '/pos', icon: ShoppingCart },
    { label: 'Productos', path: '/products', icon: Beer },
    { label: 'Inventario', path: '/inventory', icon: Package },
    { label: 'Promociones', path: '/promotions', icon: Tag },
    { label: 'Reportes', path: '/reports', icon: BarChart },
    { label: 'Ventas', path: '/ventas', icon: FileText },
    { label: 'Clientes', path: '/clientes', icon: Users },
    { label: 'Configuración', path: '/settings', icon: Settings },
];

export const Sidebar = ({ isOpen, onClose }: SidebarProps) => {
    return (
        <>
            {/* Overlay for mobile */}
            {isOpen && (
                <div
                    className="sidebar-overlay"
                    onClick={onClose}
                />
            )}

            <aside className={clsx('sidebar', isOpen && 'open')}>
                <nav className="sidebar-nav">
                    {NAV_ITEMS.map((item) => (
                        <NavLink
                            key={item.path}
                            to={item.path}
                            className={({ isActive }) =>
                                clsx('sidebar-link', isActive && 'active')
                            }
                            onClick={onClose}
                        >
                            <item.icon size={20} />
                            <span>{item.label}</span>
                        </NavLink>
                    ))}
                </nav>
            </aside>
        </>
    );
};
