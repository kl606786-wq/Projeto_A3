package dev.a3.cacafantasma.repository;

import dev.a3.cacafantasma.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
