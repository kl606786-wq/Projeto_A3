package dev.a3.cacafantasma.repository;

import dev.a3.cacafantasma.model.BancosSeguros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BancosSegurosRepository extends JpaRepository<BancosSeguros, Long> {

    boolean existsByAppBancoSeguroIgnoreCase(String appBancoSeguro);

    boolean existsByLinksBancoSeguroIgnoreCase(String linksBancoSeguro);
}
