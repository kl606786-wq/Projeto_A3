package dev.a3.cacafantasma.controller;

import dev.a3.cacafantasma.dto.AdminRequestDto;
import dev.a3.cacafantasma.dto.AdminResponseDto;
import dev.a3.cacafantasma.dto.ApiResponse;
import dev.a3.cacafantasma.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdminResponseDto>>> listarAdmins() {
        List<AdminResponseDto> admins = adminService.getAllAdmins();
        return ResponseEntity.ok(ApiResponse.ok(admins));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AdminResponseDto>> criarAdmin(@Valid @RequestBody AdminRequestDto request) {
        AdminResponseDto created = adminService.createAdmin(request);
        return ResponseEntity.ok(ApiResponse.ok(created, "Admin criado com sucesso"));
    }
}
