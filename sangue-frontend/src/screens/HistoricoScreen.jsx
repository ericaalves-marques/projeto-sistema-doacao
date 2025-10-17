// src/screens/HistoricoScreen.jsx
import React, { useEffect, useState, useContext } from "react";
import { AuthContext } from "../context/AuthContext";
import api from "../services/api";
import "../App.css";

const HistoricoScreen = () => {
  const { user } = useContext(AuthContext);
  const [agendamentos, setAgendamentos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const fetchHistorico = async () => {
      try {
        const response = await api.get(`/agendamentos/user/${user.id}`);
        setAgendamentos(response.data);
      } catch (err) {
        setError("Erro ao carregar histórico.");
      } finally {
        setLoading(false);
      }
    };

    fetchHistorico();
  }, [user.id]);

  if (loading) return <p>Carregando histórico...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="historico-container">
      <h2>Meu Histórico de Agendamentos</h2>
      {agendamentos.length === 0 ? (
        <p>Você ainda não possui agendamentos.</p>
      ) : (
        <ul className="historico-list">
          {agendamentos.map((agendamento) => (
            <li key={agendamento.id} className="historico-card">
              <h3>{agendamento.campanha?.titulo || "Agendamento Geral"}</h3>
              <p><strong>Data:</strong> {new Date(agendamento.data).toLocaleDateString()}</p>
              <p><strong>Horário:</strong> {agendamento.horario}</p>
              {agendamento.observacoes && (
                <p><strong>Observações:</strong> {agendamento.observacoes}</p>
              )}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default HistoricoScreen;
