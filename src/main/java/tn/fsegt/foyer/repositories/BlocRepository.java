package tn.fsegt.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fsegt.foyer.entities.Bloc;

public interface BlocRepository extends JpaRepository<Bloc, Long> {
}