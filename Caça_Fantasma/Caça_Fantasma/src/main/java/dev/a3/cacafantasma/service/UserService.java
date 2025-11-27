package dev.a3.cacafantasma.service;

import dev.a3.cacafantasma.dto.UserRequestDto;
import dev.a3.cacafantasma.dto.UserResponseDto;
import dev.a3.cacafantasma.model.User;
import dev.a3.cacafantasma.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }

    public List<UserResponseDto> getAllUsuarios() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponseDto createUsuario(UserRequestDto dto) {
        User user = new User();
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        user.setSenha(dto.getSenha());
        user.setCpf(dto.getCpf());
        user.setTelefone(dto.getTelefone());

        User saved = userRepository.save(user);
        return toResponse(saved);
    }

    public UserResponseDto login(String email, String senha) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!user.getSenha().equals(senha)) {
            throw new RuntimeException("Senha incorreta");
        }

        return toResponse(user);
    }

    private UserResponseDto toResponse(User user) {
        return new UserResponseDto(
                user.getIdUsuario(),
                user.getNome(),
                user.getEmail(),
                user.getCpf(),
                user.getTelefone(),
                user.getDataCriacao(),
                null
        );
    }
}
