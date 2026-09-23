package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Ricambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface RicambioRepository extends JpaRepository<Ricambio, String> {}