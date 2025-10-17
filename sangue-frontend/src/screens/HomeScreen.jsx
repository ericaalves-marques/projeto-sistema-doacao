// src/screens/HomeScreen.jsx
import React, { useContext } from "react";
import { useNavigate } from "react-router-dom";
import { AuthContext } from "../context/AuthContext";
import "../App.css";

const HomeScreen = () => {
  const { user, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  return (
    <div className="home-container">
      <header className="home-header">
        <h1>Bem-vindo(a), {user?.name || "Usuário"}!</h1>
        <button className="logout-button" onClick={logout}>
          Sair
        </button>
      </header>

      <div className="home-menu">
        <div className="menu-card" onClick={() => navigate("/campanhas")}>
          <h3>Campanhas</h3>
          <p>Veja as campanhas ativas</p>
        </div>
        <div className="menu-card" onClick={() => navigate("/agendamento")}>
          <h3>Agendamento</h3>
          <p>Agende sua doação</p>
        </div>
        <div className="menu-card" onClick={() => navigate("/historico")}>
          <h3>Histórico</h3>
          <p>Confira suas ações passadas</p>
        </div>
        <div className="menu-card" onClick={() => navigate("/perfil")}>
          <h3>Perfil</h3>
          <p>Edite suas informações</p>
        </div>
        <div className="menu-card" onClick={() => navigate("/mapa-hemocentros")}>
          <h3>Mapa de Hemocentros</h3>
          <p>Encontre hemocentros próximos</p>
        </div>
      </div>
    </div>
  );
};

export default HomeScreen;
