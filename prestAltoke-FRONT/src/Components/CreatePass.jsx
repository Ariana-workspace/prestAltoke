import "./styles/Password.css";

const CreatePass = () => {
  return (
    <div className='container-recu'>
      <img className="img-alfin" src='./public/icons/fondo.png'/>
      <div className="cont-cp">
        <form>
          <h1 className="cp-t">Crea tu contraseña</h1>
          <p>Por seguridad ingresa tu correo para enviarte el enlace de recuperación</p>
          <div className="divs">
            <div class="input-container-cp">
          <img src="/public/icons/candado.png" alt="email"/>
          <input className="input-recu" type="email" placeholder="Escribe tu nueva contraseña"/>
          </div>

          <div class="input-container-cp">
          <img src="/public/icons/candado.png" alt="email"/>
          <input className="input-recu" type="email" placeholder="Confirma tu nueva contraseña"/>
          </div>
          </div>

           <div className="consideraciones">
            <h4>Ten en consideración lo siguiente:</h4>
            <ul>
              <li>Su contraseña debe tener entre 8 a 12 caracteres</li>
            <li>Debe contener mínimo una mayúscula</li>
            <li>Debe contener mínimo un número</li>
            <li>Los caracteres especiales permitidos son:!@#$&</li>
            </ul>

          </div>

          <div className="consentimiento-cp">
            <input type="checkbox" />
            <label htmlFor="">Confirmo que mis credenciales son <b>únicas, intransferibles y su uso es bajo mi responsabilidad</b></label>
          </div>
          
          <button className="btn-cp">Enviar enlace</button>
        </form>

      </div>
    </div>
  )
}

export default CreatePass
