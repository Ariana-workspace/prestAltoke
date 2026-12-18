using prestAltoke_NET.Domain.Models;

namespace prestAltoke_NET.Application.port.@in.lead
{
    public interface RegistrarLeadUseCase
    {
        Lead crearLead(string correo, string dni, string celular, long asesorId, long canalAtencion);
    }
}
