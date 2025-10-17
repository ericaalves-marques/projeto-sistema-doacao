import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import HomeScreen from "./screens/HomeScreen";
import CadastroScreen from "./screens/CadastroScreen";
import CampanhasScreen from "./screens/CampanhasScreen";
import HistoricoScreen from "./screens/HistoricoScreen";
import PerfilScreen from "./screens/PerfilScreen";

export default function App() {
  return (
    <Router>
      <Navbar />
      <div className="p-4">
        <Routes>
          <Route path="/" element={<HomeScreen />} />
          <Route path="/cadastro" element={<CadastroScreen />} />
          <Route path="/campanhas" element={<CampanhasScreen />} />
          <Route path="/historico" element={<HistoricoScreen />} />
          <Route path="/perfil" element={<PerfilScreen />} />
        </Routes>
      </div>
    </Router>
  );
}
