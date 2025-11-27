package dev.a3.cacafantasma.service;

import dev.a3.cacafantasma.repository.BancosSegurosRepository;
import org.springframework.stereotype.Service;

@Service
public class BancosSegurosService {

    private final BancosSegurosRepository bancosSegurosRepository;

    public BancosSegurosService(BancosSegurosRepository bancosSegurosRepository) {
        this.bancosSegurosRepository = bancosSegurosRepository;
    }

    // Verificar nome OU link no BD
    public boolean verificarBancoOuLink(String valor) {
        return bancosSegurosRepository.existsByAppBancoSeguroIgnoreCase(valor)
                || bancosSegurosRepository.existsByLinksBancoSeguroIgnoreCase(valor);
    }
}
