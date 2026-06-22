package org.example;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Depart {
    private UUID id;
    private Trajet trajet;
    private LocalDateTime dateHeure;
    private int placesDisponibles;
    private StatutDepart statut;
    private Vehicule vehicule;

    public Depart(UUID id, Trajet trajet, LocalDateTime dateHeure, int placesDisponibles,
                  StatutDepart statut, Vehicule vehicule) {
        this.id = id;
        this.trajet = trajet;
        this.dateHeure = dateHeure;
        this.placesDisponibles = placesDisponibles;
        this.statut = statut;
        this.vehicule = vehicule;
    }

    public boolean reduirePlaces(int n) {
        if (n > placesDisponibles) {
            return false;
        }
        placesDisponibles -= n;
        if (placesDisponibles == 0) {
            statut = StatutDepart.COMPLET;
        }
        return true;
    }

    public void augmenterPlaces(int n) {
        placesDisponibles += n;
        if (statut == StatutDepart.COMPLET && placesDisponibles > 0) {
            statut = StatutDepart.PLANIFIE;
        }
    }

    public double tauxRemplissage() {
        int placesVendues = vehicule.getCapacite() - placesDisponibles;
        return ((double) placesVendues / vehicule.getCapacite()) * 100;
    }
}