import "./styles/CapaHome.css";

const CapaHome = () => {
  return (
    <div className="container-capa">
      <div className="c-validacion">
        <img className="img-validacion" src="./public/icons/check.svg" alt="" />
        <h1 className="t-validacion">¡Validación exitosa!</h1>
        <div className="d-validacion">
            <p className="p-validacion">El código ha sido validado con éxito, podrás realizar el registro sin problemas</p>
        </div>
        <button className="btn-validacion">Continuar</button>
      </div>
    </div>
  )
}

export default CapaHome
