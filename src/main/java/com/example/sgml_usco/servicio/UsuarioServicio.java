package com.example.sgml_usco.servicio;

import com.example.sgml_usco.modelo.Usuario;
import com.example.sgml_usco.repositorio.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicio {

    private final UsuarioRepository usuarioRepository;
    private String email;
    private Long id;

    public UsuarioServicio(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public void crearUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    public Optional<Usuario> obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }



    public List<Usuario> listarPorRol(String nombreRol) {
        return usuarioRepository.findByRol_Nombre(nombreRol);
    }




    public void eliminarUsuario(Long id) {
        this.id = id;
        usuarioRepository.deleteById(id);
    }

    public void obtenerUsuarioPorEmail(String email) {
    }
}
