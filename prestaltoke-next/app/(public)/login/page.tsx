"use client";
import { useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";
import "./Login.css";
import { login} from "../../../services/auth/loginService"
const Login = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const router = useRouter();

  const iniciarSesion = async (
    e : React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    try{
      const usuario = await login(email, password);
      console.log("Usuario logueado:", usuario);
      localStorage.setItem("token", usuario.token);
      localStorage.setItem("id_usuario",usuario.id_usuario)
      localStorage.setItem("email", usuario.email)
      router.push("/"); 
    }catch(error){
        console.error("Error al iniciar sesión:", error);
    }
  }
  
  
  return (
    <div className="container-login">
      
      <img className="img-alfin" src='/icons/fondo.png'/>
      <div className="container-form">
        <form onSubmit={iniciarSesion}>
          <h1 className="title-login">Inicia sesión</h1>
          <div className="casillas">
            <div className="input-container">
          <img src="/icons/correo-electronico.png" alt="email"/>
          <input type="text"
          value={email}
          onChange={(e) => setEmail(e.target.value)}className="c-input"
          placeholder="Escribe tu correo"
          />
          </div>
            <div className="input-container">
          <img src="/icons/candado.png" alt="email"/>
          <input 
          type="password" 
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          className="c-input" placeholder="Escribe tu contraseña"
          />
          </div>
          </div>
          <Link className="olvidar" href="/recuperacion">He olvidado mi contraseña</Link>

          <p className="p-tp">Términos y condiciones del servicio <a href="/recuperacion">aquí</a></p>
          <button type="submit" >Ingresar</button>
        </form>

      </div>
    </div>
  )
}

export default Login
