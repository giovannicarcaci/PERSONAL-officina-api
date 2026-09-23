package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Intervento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface InterventoRepository extends JpaRepository<Intervento, Integer> {}