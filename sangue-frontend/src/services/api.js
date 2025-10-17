// src/services/api.js
import axios from "axios";

// Cria uma instância do Axios
const api = axios.create({
  baseURL: "http://localhost:8080", // Substitua pelo endpoint do seu backend
  headers: {
    "Content-Type": "application/json",
  },
});

// Interceptor para incluir o token JWT em todas as requisições, se existir
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) {
      config.headers["Authorization"] = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Você pode adicionar interceptors de resposta aqui, caso queira tratar erros globalmente
// api.interceptors.response.use(
//   (response) => response,
//   (error) => {
//     // exemplo: logout automático se 401
//     if (error.response && error.response.status === 401) {
//       localStorage.removeItem("token");
//       window.location.href = "/login";
//     }
//     return Promise.reject(error);
//   }
// );

export default api;
