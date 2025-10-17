// src/screens/CampanhasScreen.jsx
import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import "../App.css";

const CampanhasScreen = () => {
  const [campanhas, setCampanhas] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const fetchCampanhas = async () => {
      try {
        const response = await api.get("/campanhas"); // endpoint do backend
        setCampanhas(response.data);
      } catch (err) {
        setError("Erro ao carregar campanhas.");
      } finally {
        setLoading(false);
      }
    };

    fetchCampanhas();
  }, []);

  if (loading) return <p>Carregando campanhas...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="campanhas-container">
      <h2>Campanhas Ativas</h2>
      <div className="campanhas-list">
        {campanhas.map((campanha) => (
          <div
            key={campanha.id}
            className="campanha-card"
            onClick={() => navigate(`/campanha/${campanha.id}`)}
          >
            <h3>{campanha.titulo}</h3>
            <p>{campanha.descricao.substring(0, 100)}...</p>
          </div>
        ))}
      </div>
    </div>
  );
};

export default CampanhasScreen;
