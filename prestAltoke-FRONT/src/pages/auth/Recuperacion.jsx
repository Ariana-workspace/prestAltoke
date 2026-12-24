import "../../styles/Recuperacion.css";
const Recuperacion = () => {
  console.log("Recuperacion montado, ruta:", window.location.pathname);
  return (
    <div className="container-recu">
      
      <img className="img-recuperacion" src='./public/icons/fondo.png'/>
      <div className="cont-form">
        <form className="form-recu">
          <h1 className="recu-ti">Recupera tu cuenta</h1>
          <p className="recu-p">Por seguridad es necesario crear una nueva contraseña para continuar</p>
          <div className="divs-recu">
            <div class="input-container">
          <img className="recu" src="/public/icons/candado.png" alt="email"/>

          <input className="input-recu" type="email" placeholder="Escribe tu correo"/>
          </div>
          </div>

          <button className="btn-pass">Enviar enlace</button>
        </form>

      </div>
    </div>
  )
}

export default Recuperacion
