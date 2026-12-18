using prestAltoke_NET.Domain.Models;

namespace prestAltoke_NET.Application.port.@in.modulo
{
    public interface CrearModuloUseCase
{
        Modulo crear(string nombre, string descripcion, Estado estado);
}
}
