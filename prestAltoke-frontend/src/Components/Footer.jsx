import "../styles/Footer.css";
const Footer = () => {
  return (
    <div className='container-footer'>
     <div className="contactar">
        <h3>Contáctanos las 24 horas:
            
                <img src="./public/icons/whatsapp.png"/>
                <img src="./public/icons/messenger.png"/>
            
        </h3>
     </div>
    <div className="areas">
        <div className="conocenos">
            <h2>Conócenos</h2>
            <a href="/">Acceso a Información Pública SMV</a>
            <a href="/">Comunicados</a>
            <a href="/">Equipo Directivo</a>
            <a href="/">Relación con Inversionistas</a>
            <a href="/">Memoria financiera</a>
            <a href="/">Informes de clasificación</a>
        </div>

        <div className="conocenos">
            <h2>Legal</h2>
            <a href="/">Política de Privacidad – Depósito a Plazo Fijo</a>
            <a href="/">Política de Privacidad y Protección de Datos Personales - Prospectos de Clientes</a>
            <a href="/">Política de Privacidad y Protección de Datos Personales</a>
            <a href="/">Hoja Informativa de VideoVigilancia</a>
            <a href="/">Términos y Condiciones Legales de Uso de Canales Digitales del Banco</a>
            <a href="/">SBS</a>
            <a href="/">BCRP</a>
            <a href="/">Cumplimiento e Idoneidad</a>
        </div>

        <div className="conocenos">
            <h2>Transparencia</h2>
            <a href="/">Tasas, Tarifas y Fórmulas</a>
            <a href="/">Servicios Notariales</a>
            <a href="/">Atención preferente</a>
            <a href="/">Información estadística de reclamos</a>
            <a href="/">Código de buenas prácticas</a>
            <a href="/">Información adicional al usuario</a>
            <a href="/">Política de seguridad y salud en el trabajo</a>
            <a href="/">Créditos no vigentes</a>
        </div>
    </div>
    <div className="novedades">
         <h3>Conoce nuestras novedades en: 
            <img src="./public/icons/facebook.png"/>
            <img src="./public/icons/ig.png"/>
            <img src="./public/icons/yt.png"/>
            <img src="./public/icons/in.png"/>
         </h3>
    </div>
    </div>
  )
}

export default Footer
