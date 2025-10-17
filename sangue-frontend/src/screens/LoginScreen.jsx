// src/screens/LoginScreen.jsx
import React, { useState, useContext } from "react";
import { useNavigate } from "react-router-dom";
import { AuthContext } from "../context/AuthContext";
import "../App.css";

const LoginScreen = () => {
  const { login } = useContext(AuthContext);
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      // Chama a função de login do AuthContext
      await login(email, password);
      navigate("/"); // Redireciona para HomeScreen após login
    } catch (err) {
      setError("Email ou senha incorretos.");
    }
  };

  return (
    <div className="login-container">
      <h2>Login</h2>
      <form className="login-form" onSubmit={handleSubmit}>
        <label>
          Email:
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </label>

        <label>
          Senha:
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </label>

        {error && <p className="error">{error}</p>}

        <button type="submit">Entrar</button>
      </form>

      <p>
        Não tem conta?{" "}
        <span className="link" onClick={() => navigate("/cadastro")}>
          Cadastre-se
        </span>
      </p>
    </div>
  );
};

export default LoginScreen;
