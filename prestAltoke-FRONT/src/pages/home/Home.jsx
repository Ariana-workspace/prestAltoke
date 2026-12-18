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
          <h1>Hazlo fácil y rápido</h1>
          <h3>Descubre si tienes un préstamo preaprobado y participa en el sorteo</h3>

          <input className="dni-input" placeholder="Tu número de DNI aquí"></input>

          <select name="" id="0">
            <option>Operador</option>
            <option>Claro</option>
            <option>Movistar</option>
            <option>Entel</option>
            <option>Bitel</option>
          </select>
          <input className="num-input" placeholder="Tu número de celular aquí"></input>
          <div className="consentimiento">
            <input type="checkbox" />
            <label htmlFor="">He leído y acepto la <b>Consentimiento para el Tratamiento de mis datos personales con finalidades comerciales</b></label>
          </div>

          <button onClick={mostrarCapa} className="btn-form">Descubrir ahora</button>
        </form>
      </div>
      <div className="terminos">

      </div>
      <Novedades/>
    </div>
  )
}

export default Home
