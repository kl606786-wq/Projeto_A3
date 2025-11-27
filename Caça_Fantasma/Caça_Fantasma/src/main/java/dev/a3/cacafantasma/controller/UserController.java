package dev.a3.cacafantasma.controller;

import dev.a3.cacafantasma.dto.UserRequestDto;
import dev.a3.cacafantasma.dto.UserResponseDto;
import dev.a3.cacafantasma.dto.ApiResponse;
import dev.a3.cacafantasma.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/usuario")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> listarUsuarios() {
        List<UserResponseDto> usuarios = userService.getAllUsuarios();
        return ResponseEntity.ok(ApiResponse.ok(usuarios, "Usuarios listados com sucesso!"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> criarUsuario(@RequestBody UserRequestDto request) {
        System.out.println("📌 CHEGOU NO BACKEND: ");
        System.out.println("Nome: " + request.getNome());
        System.out.println("Email: " + request.getEmail());
        System.out.println("Senha: " + request.getSenha());
        System.out.println("CPF: " + request.getCpf());
        System.out.println("Telefone: " + request.getTelefone());
        UserResponseDto created = userService.createUsuario(request);
        return ResponseEntity.status(201).body(ApiResponse.ok(created, "Usuário criado com sucesso!"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponseDto>> login(@RequestBody Map<String, String> loginDto) {
        String email = loginDto.get("email");
        String senha = loginDto.get("senha");

        UserResponseDto usuario = userService.login(email, senha);
        return ResponseEntity.ok(ApiResponse.ok(usuario, "Login realizado com sucesso!"));
    }
}
