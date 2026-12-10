import { NavLink } from 'react-router-dom';
import { FaHouse, FaSquarePlus, FaTableColumns } from 'react-icons/fa6';

export default function Navbar() {
  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
      <div className="container">
        <NavLink to="/" className="navbar-brand d-flex align-items-center">
          <FaHouse className="me-2" />
          Job Tracker
        </NavLink>
        <div className="navbar-nav ms-auto">
          <NavLink to="/dashboard" className="nav-link d-flex align-items-center">
            <FaTableColumns className="me-2" />
            Dashboard
          </NavLink>
          <NavLink to="/add-entry" className="nav-link d-flex align-items-center">
            <FaSquarePlus className="me-2" />
            Add Entry
          </NavLink>
        </div>
      </div>
    </nav>
  );
}
