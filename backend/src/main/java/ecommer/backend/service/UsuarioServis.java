package ecommer.backend.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ecommer.backend.model.UsuarioModel;
import ecommer.backend.repositories.UsuarioRepo;

@Service
public class UsuarioServis {
    @Autowired
    private UsuarioRepo usuarioRepository;

    public ArrayList<UsuarioModel> getUsuarios() {
        return (ArrayList<UsuarioModel>) usuarioRepository.findAll();
    }

    public UsuarioModel saveUsuario(UsuarioModel usuario) {
        if (usuario.getEstado() == null) {
            usuario.setEstado(true);
        }
        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioModel> getById(Long id) {
        return usuarioRepository.findById(id);
    }

    public UsuarioModel updateById(UsuarioModel request, Long id) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(request.getNombre());
            usuario.setApellido(request.getApellido());
            usuario.setCi(request.getCi());
            usuario.setUser(request.getUser());
            // Nota: Si el password viene vacío en el request, podrías validar no sobreescribirlo
            if(request.getPassword() != null && !request.getPassword().isEmpty()){
                usuario.setPassword(request.getPassword());
            }
            usuario.setCargo(request.getCargo());
            usuario.setEstado(request.getEstado());
            return usuarioRepository.save(usuario);
        }).orElse(null);
    }

    public boolean deleteUsuario(Long id) {
        try {
            usuarioRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
