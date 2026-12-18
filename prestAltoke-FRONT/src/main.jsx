
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Routes, Route } from 'react-router-dom'

import './index.css'

import Login from "./pages/auth/Login";
import Recuperacion from "./pages/auth/Recuperacion";
import Footer from './Components/Footer';
import Novedades from './Components/Novedades';
import Navegador from './Components/Navegador';
import Home from './pages/home/Home';
import CreatePass from './Components/CreatePass';

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/recuperacion" element={<Recuperacion />} />
        <Route path="/crear-pass" element={<CreatePass/>}/>
        <Route path="/novedades" element={<Novedades />} />
      </Routes>
    </BrowserRouter>
  </StrictMode>,
)
