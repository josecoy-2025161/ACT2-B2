package com.josecoy.tienda.service;

import com.josecoy.tienda.entity.Usuario;
import com.josecoy.tienda.exception.ResourceNotFoundException;
import com.josecoy.tienda.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private final UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario crear(Usuario usuario) {
        // Siempre encriptar al crear
        usuario.setIdUsuario(null);
        usuario.setPasswordUser(passwordEncoder.encode(usuario.getPasswordUser()));
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario actualizar(Integer id, Usuario usuario) {
        Usuario existente = buscarPorId(id);
        existente.setNombreUsuario(usuario.getNombreUsuario());
        existente.setApellidoUsuario(usuario.getApellidoUsuario());
        existente.setEdadUsuario(usuario.getEdadUsuario());
        existente.setCorreoUsuario(usuario.getCorreoUsuario());

        // Manejo correcto de contraseña
        if (usuario.getPasswordUser() == null || usuario.getPasswordUser().isBlank()) {
            // Mantener la contraseña actual
        } else {
            existente.setPasswordUser(
                    passwordEncoder.encode(usuario.getPasswordUser())
            );
        }
        return usuarioRepository.save(existente);
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Usuario con ID no encontrado " + id));
    }

    @Override
    public void eliminar(Integer id) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado con ID:" + id);
        }
        usuarioRepository.deleteById(id);
    }

}
