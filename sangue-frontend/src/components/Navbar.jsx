import { Link } from "react-router-dom";
import { useState } from "react";

export default function Navbar() {
  const [open, setOpen] = useState(false);

  return (
    <nav className="bg-red-600 text-white px-4 py-3 shadow-md">
      <div className="flex justify-between items-center">
        <h1 className="font-bold text-lg">Sistema de Doação de Sangue</h1>
        <button className="md:hidden" onClick={() => setOpen(!open)}>☰</button>

        <ul className="hidden md:flex gap-6">
          <li><Link to="/">Início</Link></li>
          <li><Link to="/campanhas">Campanhas</Link></li>
          <li><Link to="/cadastro">Cadastro</Link></li>
          <li><Link to="/historico">Histórico</Link></li>
          <li><Link to="/perfil">Perfil</Link></li>
        </ul>
      </div>

      {open && (
        <ul className="flex flex-col mt-3 md:hidden">
          <li><Link to="/" onClick={() => setOpen(false)}>Início</Link></li>
          <li><Link to="/campanhas" onClick={() => setOpen(false)}>Campanhas</Link></li>
          <li><Link to="/cadastro" onClick={() => setOpen(false)}>Cadastro</Link></li>
          <li><Link to="/historico" onClick={() => setOpen(false)}>Histórico</Link></li>
          <li><Link to="/perfil" onClick={() => setOpen(false)}>Perfil</Link></li>
        </ul>
      )}
    </nav>
  );
}
