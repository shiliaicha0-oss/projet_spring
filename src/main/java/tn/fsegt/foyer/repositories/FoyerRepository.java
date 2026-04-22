package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Foyer;

public interface FoyerRepository extends JpaRepository<Foyer, Long> {
}