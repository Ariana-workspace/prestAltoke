import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import "../../styles/Login.css";
import { login} from "../../services/auth/loginService"
const Login = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const iniciarSesion = async (e) => {
    e.preventDefault();
    try{
      const usuario = await login(email, password);
      console.log("Usuario logueado:", usuario);
      localStorage.setItem("token", usuario.token);
      localStorage.setItem("id_usuario",usuario.id_usuario)
      localStorage.setItem("email", usuario.email)
      navigate("/"); 
    }catch(error){
        console.error("Error al iniciar sesión:", error);
    }
  }
  
  
  return (
    <div className="container-login">
      
      <img className="img-alfin" src='./public/icons/fondo.png'/>
      <div className="container-form">
        <form onSubmit={iniciarSesion}>
          <h1 className="title-login">Inicia sesión</h1>
          <div className="casillas">
            <div className="input-container">
          <img src="/public/icons/correo-electronico.png" alt="email"/>
          <input type="text"
          value={email}
          onChange={(e) => setEmail(e.target.value)}className="c-input"
          placeholder="Escribe tu correo"
          required="true"/>
          </div>
            <div className="input-container">
          <img src="/public/icons/candado.png" alt="email"/>
          <input 
          type="password" 
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          className="c-input" placeholder="Escribe tu contraseña"
          required="true"/>
          </div>
          </div>
          <Link className="olvidar" to="/recuperacion">He olvidado mi contraseña</Link>

          <p className="p-tp">Términos y condiciones del servicio <a href="/recuperacion">aquí</a></p>
          <button type="submit" >Ingresar</button>
        </form>

      </div>
    </div>
  )
}

export default Login
