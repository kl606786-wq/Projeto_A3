package dev.a3.cacafantasma.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// Faz um teste no navegador para verificar se o backend está ativo, e usa o controller como caminho para a chamada de requisições
@RestController
public class TestController {

    @GetMapping("/test")
    public String testConnection() {
        return "Backend ativo e recebendo chamadas!";
    }
}
