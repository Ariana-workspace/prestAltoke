using System.Runtime.InteropServices;

namespace prestAltoke_NET.Domain.Models
{
    public class Lead
    {
        public long id { get; set; }
        public string correo { get; set; }
        public string dni { get; set; }
        public string celular { get; set; }
        public long asesorId { get; set; }
        public long canalAtencion { get; set; }
        public Boolean consentimientoDatos { get; set; }
        public Boolean consentimientoComercial { get; set; }

        public Lead(long id, string correo, string dni, string celular, long asesorId, long canalAtencion, Boolean consentimientoDatos, Boolean consentimientoComercial)
        {
            this.id = id;
            this.correo = correo;
            this.dni = dni;
            this.celular = celular;
            this.asesorId = asesorId;
            this.canalAtencion = canalAtencion;
            this.consentimientoDatos = consentimientoDatos;
            this.consentimientoComercial = consentimientoComercial;
        }
        public Lead(long id, String correo, String dni, String celular,
                long canalAtencion, long asesorId)
        {
            this.id = id;
            this.correo = correo;
            this.dni = dni;
            this.celular = celular;
            this.canalAtencion = canalAtencion;
            this.asesorId = asesorId;
        }
    }
}
