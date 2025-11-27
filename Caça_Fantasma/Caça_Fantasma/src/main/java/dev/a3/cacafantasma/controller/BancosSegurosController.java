package dev.a3.cacafantasma.controller;

import dev.a3.cacafantasma.dto.ApiResponse;
import dev.a3.cacafantasma.dto.BancosSegurosRequestDto;
import dev.a3.cacafantasma.dto.BancosSegurosResponseDto;
import dev.a3.cacafantasma.service.BancosSegurosService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/BancosSeguros")
@CrossOrigin(origins = "http://localhost:8080") // permite acesso do front
public class BancosSegurosController {

    private final BancosSegurosService bancosSegurosService;

    public BancosSegurosController(BancosSegurosService bancosSegurosService) {
        this.bancosSegurosService = bancosSegurosService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BancosSegurosResponseDto>>> listarBancosSeguros() {
        List<BancosSegurosResponseDto> bancos = bancosSegurosService.getAllBancosSeguros();
        return ResponseEntity.ok(ApiResponse.ok(bancos));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BancosSegurosResponseDto>> criarBancoSeguro(@Valid @RequestBody BancosSegurosRequestDto request) {
        BancosSegurosResponseDto created = bancosSegurosService.createBancosSeguros(request);
        return ResponseEntity.ok(ApiResponse.ok(created, "Banco seguro criado com sucesso"));
    }

    // 🔍 NOVO ENDPOINT: CONSULTAR SE BANCO É SEGURO
    @GetMapping("/consultar/{nomeBanco}")
    public ResponseEntity<?> consultarBanco(@PathVariable String nomeBanco) {
        return ResponseEntity.ok(bancosSegurosService.consultarBanco(nomeBanco));
    }
}
