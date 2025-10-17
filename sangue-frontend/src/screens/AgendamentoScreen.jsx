// src/screens/AgendamentoScreen.jsx
import React, { useState, useEffect, useContext } from "react";
import { useParams, useNavigate } from "react-router-dom";
import api from "../services/api";
import { AuthContext } from "../context/AuthContext";
import "../App.css";

const AgendamentoScreen = () => {
  const { id } = useParams(); // id da campanha (opcional se for agendamento direto)
  const { user } = useContext(AuthContext);
  const navigate = useNavigate();

  const [campanha, setCampanha] = useState(null);
  const [data, setData] = useState("");
  const [horario, setHorario] = useState("");
  const [observacoes, setObservacoes] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  useEffect(() => {
    if (id) {
      const fetchCampanha = async () => {
        try {
          const response = await api.get(`/campanhas/${id}`);
          setCampanha(response.data);
        } catch (err) {
          setError("Erro ao carregar campanha.");
        } finally {
          setLoading(false);
        }
      };
      fetchCampanha();
    } else {
      setLoading(false);
    }
  }, [id]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setSuccess("");

    if (!data || !horario) {
      setError("Data e horário são obrigatórios.");
      return;
    }

    try {
      await api.post("/agendamentos", {
        userId: user.id,
        campanhaId: id || null,
        data,
        horario,
        observacoes,
      });
      setSuccess("Agendamento realizado com sucesso!");
      setTimeout(() => navigate("/historico"), 1500); // redireciona para histórico
    } catch (err) {
      setError("Erro ao realizar agendamento. Tente novamente.");
    }
  };

  if (loading) return <p>Carregando...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="agendamento-container">
      <h2>Agendamento {campanha ? `- ${campanha.titulo}` : ""}</h2>
      <form className="agendamento-form" onSubmit={handleSubmit}>
        <label>
          Data:
          <input
            type="date"
            value={data}
            onChange={(e) => setData(e.target.value)}
            required
          />
        </label>

        <label>
          Horário:
          <input
            type="time"
            value={horario}
            onChange={(e) => setHorario(e.target.value)}
            required
          />
        </label>

        <label>
          Observações:
          <textarea
            value={observacoes}
            onChange={(e) => setObservacoes(e.target.value)}
            placeholder="Informações adicionais (opcional)"
          />
        </label>

        {error && <p className="error">{error}</p>}
        {success && <p className="success">{success}</p>}

        <button type="submit">Agendar</button>
      </form>
    </div>
  );
};

export default AgendamentoScreen;
