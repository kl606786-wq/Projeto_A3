package dev.a3.cacafantasma.service;

import dev.a3.cacafantasma.dto.BancosSegurosRequestDto;
import dev.a3.cacafantasma.dto.BancosSegurosResponseDto;
import dev.a3.cacafantasma.dto.BancosSegurosConsultaDto;
import dev.a3.cacafantasma.model.BancosSeguros;
import dev.a3.cacafantasma.repository.BancosSegurosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BancosSegurosService {

    private final BancosSegurosRepository bancosSegurosRepository;

    public BancosSegurosService(BancosSegurosRepository bancosSegurosRepository) {
        this.bancosSegurosRepository = bancosSegurosRepository;
    }

    public List<BancosSegurosResponseDto> getAllBancosSeguros() {
        return bancosSegurosRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public BancosSegurosResponseDto createBancosSeguros(BancosSegurosRequestDto dto) {
        BancosSeguros bancosSeguros = new BancosSeguros();
        bancosSeguros.setNomeBancoSeguro(dto.getNomeBancoSeguro());
        bancosSeguros.setCnpjBancoSeguro(dto.getCnpjBancoSeguro());
        bancosSeguros.setContratoBancoSeguro(dto.getContratoBancoSeguro());
        bancosSeguros.setLinksBancoSeguro(dto.getLinksBancoSeguro());
        bancosSeguros.setAppBancoSeguro(dto.getAppBancoSeguro());

        BancosSeguros saved = bancosSegurosRepository.save(bancosSeguros);
        return toResponse(saved);
    }

    private BancosSegurosResponseDto toResponse(BancosSeguros bancosSeguros) {
        return new BancosSegurosResponseDto(
                bancosSeguros.getIdBancoSeguro(),
                bancosSeguros.getNomeBancoSeguro(),
                bancosSeguros.getCnpjBancoSeguro(),
                bancosSeguros.getContratoBancoSeguro(),
                bancosSeguros.getLinksBancoSeguro(),
                bancosSeguros.getAppBancoSeguro(),
                bancosSeguros.getDataCriacao()
        );
    }

    // 🔍 NOVO MÉTODO: CONSULTA SE O BANCO É SEGURO
    public BancosSegurosConsultaDto consultarBanco(String nomeBanco) {
        BancosSeguros banco = bancosSegurosRepository.findByNomeBancoSeguro(nomeBanco);

        if (banco != null) {
            return new BancosSegurosConsultaDto(
                    nomeBanco,
                    true,
                    "Banco encontrado. Este banco é seguro."
            );
        }

        return new BancosSegurosConsultaDto(
                nomeBanco,
                false,
                "Banco não encontrado. Este banco não é seguro."
        );
    }
}
