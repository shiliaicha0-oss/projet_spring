package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, String> {
}