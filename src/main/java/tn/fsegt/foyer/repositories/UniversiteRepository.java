package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Universite;

public interface UniversiteRepository extends JpaRepository<Universite, Long> {
}