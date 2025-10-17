// src/screens/PerfilScreen.jsx
import React, { useState, useContext } from "react";
import { AuthContext } from "../context/AuthContext";
import api from "../services/api";
import "../App.css";

const PerfilScreen = () => {
  const { user, setUser } = useContext(AuthContext);

  const [name, setName] = useState(user?.name || "");
  const [email, setEmail] = useState(user?.email || "");
  const [password, setPassword] = useState("");
  const [success, setSuccess] = useState("");
  const [error, setError] = useState("");

  const handleUpdate = async (e) => {
    e.preventDefault();
    setError("");
    setSuccess("");

    try {
      const response = await api.put(`/users/${user.id}`, {
        name,
        email,
        ...(password && { password }), // atualiza senha apenas se preenchida
      });

      setUser(response.data); // atualiza o contexto com novos dados
      setSuccess("Perfil atualizado com sucesso!");
      setPassword(""); // limpa campo de senha
    } catch (err) {
      setError("Erro ao atualizar perfil. Tente novamente.");
    }
  };

  return (
    <div className="perfil-container">
      <h2>Meu Perfil</h2>
      <form className="perfil-form" onSubmit={handleUpdate}>
        <label>
          Nome:
          <input
            type="text"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </label>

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
          Nova Senha:
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            placeholder="Deixe vazio para manter a senha atual"
          />
        </label>

        {error && <p className="error">{error}</p>}
        {success && <p className="success">{success}</p>}

        <button type="submit">Atualizar Perfil</button>
      </form>
    </div>
  );
};

export default PerfilScreen;
