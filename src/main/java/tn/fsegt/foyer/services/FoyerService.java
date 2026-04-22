package tn.fsegt.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.fsegt.foyer.entities.Foyer;
import tn.fsegt.foyer.repositories.FoyerRepository;

import java.util.List;

@Service
public class FoyerService {

    @Autowired
    FoyerRepository foyerRepository;

    // CREATE
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    // READ ALL
    public List<Foyer> getAllFoyers() {
        return foyerRepository.findAll();
    }

    // READ BY ID
    public Foyer getFoyerById(Long id) {
        return foyerRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    // DELETE
    public void deleteFoyer(Long id) {
        foyerRepository.deleteById(id);
    }
}