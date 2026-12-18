namespace prestAltoke_NET.Domain.Models
{
    public class Asesor
    {
        public long id { get; set; }
        public string nombre { get; set; }

        public Asesor(long id, string nombre)
        {
            this.id = id;
            this.nombre = nombre;
        }
    }
}
