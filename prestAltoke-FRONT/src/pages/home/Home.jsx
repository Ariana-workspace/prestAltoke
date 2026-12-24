import "../../styles/Home.css";
import Navegador from "../../Components/Navegador"
import Novedades from "../../Components/Novedades"
import CapaHome from "../../Components/CapaHome";
import {useState} from "react";
const Home = () => {
  const [mostrar, setMostrar] = useState(false);

  const mostrarCapa=(e)=>{
    e.preventDefault()
    if(mostrar === false){
      setMostrar(true)
    }else{
      setMostrar(false)
    }
  }
  return (

    <div className='container-home'>
      {mostrar && <CapaHome/>}
      <Navegador/>
      <img className="img-banner-home" src="./public/icons/BANNER-PRESTAMOS.jpg"/>

      <div className="seccion-principal">
        <div className="contenedor-c">
          <div className="mini-c">
            <img className="icon-c" src="./public/icons/icon_1.svg" alt="" />
            <div className="texto-c">
              <h3>De S/1,500 a S/40,000</h3>
              <p>Descubre si tienes un préstamo preaprobado   entre 1,500 soles hasta 40,000 soles.</p>
            </div>
        </div>

        <div className="mini-c">
            <img className="icon-c" src="./public/icons/icon_2.svg" alt="" />
            <div className="texto-c">
              <h3>Hasta 54 días para iniciar el pago</h3>
              <p>Recibe total flexibilidad para iniciar el pago de tus cuotas de préstamo.</p>
            </div>
        </div>

        <div className="mini-c">
            <img className="icon-c" src="./public/icons/icon_3.svg" alt="" />
            <div className="texto-c">
              <h3>De 12 a 48 meses para poder pagar</h3>
              <p>Elige el plazo que mas te convenga para poder pagar y cancelar tu préstamo.</p>
            </div>
        </div>
        </div>

        <form className="form-home">
          <h3 className="cn">Solicita tu préstamo fácil y rápido</h3>
          <h1 className="cp">¡Hazlo Altoke!</h1>
          <h3 className="no-bolder">Solicita tu préstamos y entra al sorteo</h3>

         <div className="dni-block">
          <label className="t-dni" htmlFor="">Datos del cliente</label>
         <input type="text" name="" value="DNI" className="dni_title"/>

         <input className="dni-input" placeholder="Tu número de DNI aquí"></input>
         </div> 

         <input className="casual-input" placeholder="Tu número de celular aquí"></input>
         <input className="casual-input" placeholder="El correo electronico aquí"></input>

         <div className="dni-block">
          <label className="t-dni" htmlFor="">Datos del cliente</label>
         <input type="text" name="" value="Tu código de asesor aquí" className="code_title"/>

         <select className="select" value="Canal de atención">
          <option value="">Canal de atención</option>
         </select>
         </div> 

          <div className="consentimiento">
            <input type="checkbox" />
            <label htmlFor="">He leído y acepto el<b>Clausula de Información y consentimiento para tratamiento datos personales</b></label>
          </div>

          <div className="consentimiento">
            <input type="checkbox" />
            <label htmlFor="">He leído y acepto la <b className="cn">Consentimiento para el Tratamiento de mis datos personales con finalidades comerciales</b></label>
          </div>

          <button onClick={mostrarCapa} className="btn-form">Registrar cliente</button>
        </form>
      </div>
      <div className="terminos">

      </div>
      <Novedades/>
    </div>
  )
}

export default Home
