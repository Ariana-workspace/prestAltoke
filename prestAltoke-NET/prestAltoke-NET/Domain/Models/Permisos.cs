namespace prestAltoke_NET.Domain.Models
{
    public class Permisos
    {
        public long id { get; set; }
        public long rolId { get; set; }
        public long moduloId { get; set; }
        public long subModuloId { get; set; }
        public Accion accionesPermitidas { get; set; }

        public Permisos(long id, long rolId, long moduloId, long subModuloId, Accion accionesPermitidas)
        {
            this.id = id;
            this.rolId = rolId;
            this.moduloId = moduloId;
            this.subModuloId = subModuloId;
            this.accionesPermitidas = accionesPermitidas;
        }
    }
}
