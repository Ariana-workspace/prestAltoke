import "../../styles/Recuperacion.css";
const Recuperacion = () => {
  return (
    <div className="container-recu">
      
      <img src='./public/icons/fondo.png'/>
      <div className="cont-form">
        <form>
          <h1>Recupera tu cuenta</h1>
          <p>Por seguridad ingresa tu correo para enviarte el enlace de recuperación</p>
          <div className="divs">
            <div class="input-container">
          <img src="/public/icons/correo-electronico.png" alt="email"/>
          <input type="email" placeholder="Escribe tu correo"/>
          </div>
          </div>
          
          <button className="btn-pass">Enviar enlace</button>
        </form>

      </div>
    </div>
  )
}

export default Recuperacion
