import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import Login from "./pages/auth/Login";
import Recuperacion from "./pages/auth/Recuperacion";
import Footer from './Components/Footer';
import Novedades from './Components/Novedades';
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <Novedades />
  </StrictMode>,
)
