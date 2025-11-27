package dev.a3.cacafantasma.service;

import dev.a3.cacafantasma.dto.AdminRequestDto;
import dev.a3.cacafantasma.dto.AdminResponseDto;
import dev.a3.cacafantasma.model.Admin;
import dev.a3.cacafantasma.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<AdminResponseDto> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public AdminResponseDto createAdmin(AdminRequestDto dto) {
        Admin admin = new Admin();
        admin.setNome(dto.getNome());
        admin.setEmail(dto.getEmail());
        admin.setSenha(dto.getSenha());
        admin.setCpf(dto.getCpf());
        admin.setTelefone(dto.getTelefone());
        Admin saved = adminRepository.save(admin);
        return toResponse(saved);
    }

    private AdminResponseDto toResponse(Admin admin) {
        return new AdminResponseDto(
                admin.getIdAdmin(),
                admin.getNome(),
                admin.getEmail(),
                admin.getCpf(),
                admin.getTelefone(),
                admin.getDataCriacao()
        );
    }
}
