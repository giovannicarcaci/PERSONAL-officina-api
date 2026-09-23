package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.DettaglioIntervento;
import it.carcacigiovanni.officinaapi.entities.DettaglioInterventoKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface DettaglioInterventoRepository extends JpaRepository<DettaglioIntervento, DettaglioInterventoKey> {}