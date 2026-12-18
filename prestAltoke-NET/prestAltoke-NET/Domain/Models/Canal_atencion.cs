namespace prestAltoke_NET.Domain.Models
{
    public class Canal_atencion
    {
        public long id { get; set; }
        public string correo { get; set; }
        public string dni { get; set; }
        public string celular { get; set; }

        public Canal_atencion(long id, string correo, string dni, string celular)
        {
            this.id = id;
            this.correo = correo;
            this.dni = dni;
            this.celular = celular;
        }
    }
}
