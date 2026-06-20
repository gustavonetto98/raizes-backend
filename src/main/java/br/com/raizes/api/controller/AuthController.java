package br.com.raizes.api.controller;

import br.com.raizes.domain.entity.PerfilUsuario;
import br.com.raizes.domain.entity.Usuario;
import br.com.raizes.infrastructure.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    public AuthController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/registrar")
    public Usuario registrar(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> dados) {
        String email = dados.get("email");
        String senha = dados.get("senha");

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        if (!usuario.getSenha().equals(senha)) {
            throw new RuntimeException("Senha inválida.");
        }

        return Map.of(
                "mensagem", "Login realizado com sucesso.",
                "token", "token-simulado-" + usuario.getId(),
                "usuarioId", usuario.getId(),
                "perfil", usuario.getPerfil()
        );
    }

    @GetMapping("/perfis")
    public PerfilUsuario[] perfis() {
        return PerfilUsuario.values();
    }
}