package com.utn.dtos;

import com.utn.entities.Usuario;

/**
 * Vista de {@link Usuario} sin datos sensibles (rol y contraseña).
 */
public record UsuarioDTO(
        Long id,
        String nombre,
        String apellido,
        String email,
        String nombreUsuario
) {
    public static UsuarioDTO desdeEntidad(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getNombreUsuario()
        );
    }
}
