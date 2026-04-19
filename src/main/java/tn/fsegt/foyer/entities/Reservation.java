package tn.fsegt.foyer.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Reservation {

    @Id
    private String idReservation;

    private LocalDate dateReservation;

    private boolean estValide;

    @ManyToOne
    private Chambre chambre;

    @ManyToMany
    private List<Etudiant> etudiants = new ArrayList<>();

    // getters & setters
}