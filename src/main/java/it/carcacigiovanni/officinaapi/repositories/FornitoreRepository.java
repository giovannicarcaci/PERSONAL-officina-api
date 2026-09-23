package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Cliente;
import it.carcacigiovanni.officinaapi.entities.Fornitore;
import it.carcacigiovanni.officinaapi.entities.Promozione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface FornitoreRepository extends JpaRepository<Fornitore, String> {}