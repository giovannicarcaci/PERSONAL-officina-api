package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.VeicoloSostitutivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface CourtesyVehicleRepository extends JpaRepository<VeicoloSostitutivo, String> {}