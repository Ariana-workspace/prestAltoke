using prestAltoke_NET.Domain.Models;

namespace prestAltoke_NET.Application.port.@in.submodulo
{
    public interface CrearSubModeloUseCase
    {
        Submodulo crear(string nombre, string descripcion, Estado estado, long moduloId);
    }
}
