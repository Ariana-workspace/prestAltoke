namespace prestAltoke_NET.Domain.Models
{
    public class Modulo
    {
        public long id { get; set; }
        public string nombre { get; set; }
        public string descripcion { get; set; }
        public Estado estado { get; set; }

        public Modulo(long id, string nombre, string descripcion, Estado estado)
        {
            this.id = id;
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.estado = estado;
        }
    }
}
