import { useEffect, useState } from "react";
import axios from "axios";

export default function Voluntarios() {
  const [voluntarios, setVoluntarios] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/voluntarios")
      .then(res => setVoluntarios(res.data))
      .catch(err => console.error(err));
  }, []);

  return (
    <div>
      <h1>Lista de Voluntários</h1>
      <ul>
        {voluntarios.map(v => (
          <li key={v.id}>
            {v.nome} - {v.email} - {v.tipoSanguineo}
          </li>
        ))}
      </ul>
    </div>
  );
}
