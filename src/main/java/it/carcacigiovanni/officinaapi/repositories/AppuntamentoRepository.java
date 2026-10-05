package it.carcacigiovanni.officinaapi.repositories;

import it.carcacigiovanni.officinaapi.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface AppuntamentoRepository extends JpaRepository<Appointment, Integer> {}