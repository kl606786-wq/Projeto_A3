package dev.a3.cacafantasma.repository;

import dev.a3.cacafantasma.model.BancosSeguros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BancosSegurosRepository extends JpaRepository<BancosSeguros, Long> {

    BancosSeguros findByNomeBancoSeguro(String nomeBancoSeguro);

}
