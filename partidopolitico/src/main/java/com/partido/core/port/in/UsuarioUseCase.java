package com.partido.core.port.in;

import com.partido.core.domain.Usuario;
import java.util.List;

public interface UsuarioUseCase {
    List<Usuario> listarTodos();
    Usuario buscarPorId(Long id);
    Usuario crear(Usuario usuario);
    Usuario actualizar(Long id, Usuario usuario);
    void eliminar(Long id);
    void generarResetToken(String email);
    void resetearPassword(String token, String nuevaPassword);
    void changePassword(String email, String oldPassword, String newPassword);
}