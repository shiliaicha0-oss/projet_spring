package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Chambre;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
}