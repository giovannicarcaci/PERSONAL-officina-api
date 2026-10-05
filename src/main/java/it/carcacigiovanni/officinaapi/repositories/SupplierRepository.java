package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Fornitore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface SupplierRepository extends JpaRepository<Fornitore, String> {}