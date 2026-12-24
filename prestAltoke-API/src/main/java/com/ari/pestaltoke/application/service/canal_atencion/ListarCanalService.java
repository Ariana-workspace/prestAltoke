package com.ari.pestaltoke.application.service.canal_atencion;

import com.ari.pestaltoke.application.port.in.canal_atencion.ListarCanalUseCase;
import com.ari.pestaltoke.application.port.out.canal_atencion.CanalRepositoryPort;
import com.ari.pestaltoke.application.port.out.rol.RolRepositoryPort;
import com.ari.pestaltoke.application.port.out.usuario.UsuarioRepositoryPort;
import com.ari.pestaltoke.domain.model.canal_atencion.Canal_atencion;
import com.ari.pestaltoke.domain.model.rol.Rol;
import com.ari.pestaltoke.domain.model.user.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarCanalService implements ListarCanalUseCase {
    private final CanalRepositoryPort port;
    private final RolRepositoryPort rolPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public ListarCanalService(CanalRepositoryPort port, RolRepositoryPort rolPort, UsuarioRepositoryPort usuarioRepositoryPort) {
        this.port = port;
        this.rolPort = rolPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }


    @Override
    public List<Canal_atencion> listarPorAsesorCanales(Long codigoAsesor) {
        User usuario = usuarioRepositoryPort.buscarPorId(codigoAsesor)
                .orElseThrow(() -> new RuntimeException("Usuario como asesor no encontrado"));

        Rol rol = rolPort.findById(usuario.getRol())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        if (!"ASESOR".equals(rol.getNombre())) {
            throw new RuntimeException("El usuario no es asesor");
        }
        return port.listarPorAsesorCanales(codigoAsesor);
    }
}
