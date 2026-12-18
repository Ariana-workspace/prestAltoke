namespace prestAltoke_NET.Domain.Models
{
    public class Submodulo
    {
        public long id { get; set; }
        public string nombre { get; set; }
        public string descripcion { get; set; }
        public Estado estado { get; set; }
        public long moduloId { get; set; }

        public Submodulo(long id, string nombre, string descripcion, Estado estado, long moduloId)
        {
            this.id = id;
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.estado = estado;
            this.moduloId = moduloId;
        } 

    }
}
