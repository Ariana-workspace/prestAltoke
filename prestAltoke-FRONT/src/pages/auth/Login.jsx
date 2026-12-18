
import "../../styles/Login.css";
const Login = () => {
  
  return (
    <div className="container-login">
      
      <img className="img-alfin" src='./public/icons/fondo.png'/>
      <div className="container-form">
        <form>
          <h1>Inicia sesión</h1>
          <div className="casillas">
            <div class="input-container">
          <img src="/public/icons/correo-electronico.png" alt="email"/>
          <input className="c-input" type="email" placeholder="Escribe tu correo"/>
          </div>
            <div class="input-container">
          <img src="/public/icons/candado.png" alt="email"/>
          <input className="c-input" type="password" placeholder="Escribe tu contraseña"/>
          </div>
          </div>
          <a className="olvidar" href="/">He olvidado mi contraseña</a>

          <p className="p-tp">Términos y condiciones del servicio <a href="/">aquí</a></p>
          <button>Ingresar</button>
        </form>

      </div>
    </div>
  )
}

export default Login
