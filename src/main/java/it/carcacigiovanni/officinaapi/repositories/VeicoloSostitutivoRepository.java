package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Cliente;
import it.carcacigiovanni.officinaapi.entities.VeicoloSostitutivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface VeicoloSostitutivoRepository extends JpaRepository<VeicoloSostitutivo, String> {}