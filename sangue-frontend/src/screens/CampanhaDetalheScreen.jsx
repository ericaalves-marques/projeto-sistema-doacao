// src/screens/CampanhaDetalheScreen.jsx
import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import api from "../services/api";
import "../App.css";

const CampanhaDetalheScreen = () => {
  const { id } = useParams(); // pega o id da rota
  const [campanha, setCampanha] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const fetchCampanha = async () => {
      try {
        const response = await api.get(`/campanhas/${id}`); // endpoint do backend
        setCampanha(response.data);
      } catch (err) {
        setError("Erro ao carregar os detalhes da campanha.");
      } finally {
        setLoading(false);
      }
    };

    fetchCampanha();
  }, [id]);

  if (loading) return <p>Carregando detalhes...</p>;
  if (error) return <p className="error">{error}</p>;
  if (!campanha) return <p>Campanha não encontrada.</p>;

  return (
    <div className="campanha-detalhe-container">
      <h2>{campanha.titulo}</h2>
      <p><strong>Descrição:</strong> {campanha.descricao}</p>
      <p><strong>Local:</strong> {campanha.local}</p>
      <p><strong>Data:</strong> {new Date(campanha.data).toLocaleDateString()}</p>
      <p><strong>Horário:</strong> {campanha.horario}</p>

      <button
        className="btn-agendar"
        onClick={() => navigate(`/agendamento/${campanha.id}`)}
      >
        Agendar participação
      </button>
    </div>
  );
};

export default CampanhaDetalheScreen;
