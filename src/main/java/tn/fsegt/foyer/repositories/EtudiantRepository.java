package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}