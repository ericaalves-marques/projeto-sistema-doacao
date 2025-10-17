// src/context/AuthContext.jsx
import React, { createContext, useState, useEffect } from "react";
import api from "../services/api";

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [token, setToken] = useState(() => localStorage.getItem("token") || "");

  // Mantém o token no header do Axios
  useEffect(() => {
    if (token) {
      api.defaults.headers.common["Authorization"] = `Bearer ${token}`;
      localStorage.setItem("token", token);
    } else {
      delete api.defaults.headers.common["Authorization"];
      localStorage.removeItem("token");
    }
  }, [token]);

  // Função de login
  const login = async (email, password) => {
    const response = await api.post("/auth/login", { email, password });
    const { token: jwt, user: userData } = response.data;
    setToken(jwt);
    setUser(userData);
  };

  // Função de registro
  const registrar = async ({ name, email, password }) => {
    const response = await api.post("/auth/register", { name, email, password });
    return response.data;
  };

  // Função de logout
  const logout = () => {
    setUser(null);
    setToken("");
  };

  return (
    <AuthContext.Provider value={{ user, setUser, token, login, registrar, logout }}>
      {children}
    </AuthContext.Provider>
  );
};
