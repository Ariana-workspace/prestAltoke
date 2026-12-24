import "../../../Components/styles/Novedades.css";
const Novedades = () => {
  return (
    <div className='container-novedades'>

      <div className="triple">
         <div className="primero"> <h3>© Alfin Banco 2025 / All Rights Reserved</h3></div>
            
            <div className="segundo">
                <h3>Conoce nuestras novedades en :</h3>
                <img className="img-nov" src="/icons/facebook.png"/>
                <img className="img-nov" src="/icons/ig.png"/>
                <img className="img-nov" src="/icons/yt.png"/>
                <img className="img-nov" src="/icons/in.png"/>
                </div>
                <div className="tercero">
                    Banca Telefónica: 01 613 0004
                    <br />
                    Powered By: <b>ALFIN BANCO</b>
                </div>
         
    </div>
    </div>
  )
}

export default Novedades