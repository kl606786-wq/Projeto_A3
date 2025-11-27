package dev.a3.cacafantasma.controller;

import dev.a3.cacafantasma.service.BancosSegurosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bancos")
@CrossOrigin(origins = { "http://127.0.0.1:5500", "http://localhost:5500" })
public class BancosSegurosController {

    private final BancosSegurosService bancosSegurosService;

    public BancosSegurosController(BancosSegurosService bancosSegurosService) {
        this.bancosSegurosService = bancosSegurosService;
    }

    @GetMapping("/verificar")
    public ResponseEntity<?> verificarBanco(@RequestParam String valor) {
        boolean seguro = bancosSegurosService.verificarBancoOuLink(valor);

        if (seguro) {
            return ResponseEntity.ok("Link seguro! ✔");
        }
        return ResponseEntity.status(404).body("Link suspeito ou não encontrado ❌");
    }
}
