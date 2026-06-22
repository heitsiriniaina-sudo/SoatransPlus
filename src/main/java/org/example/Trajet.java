package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Trajet {
    private UUID id;
    private String villeDepart;
    private String villeArrivee;
    private double distanceKm;
    private double prixBase;

    public double getDuree() {
        double vitesseMoyenneKmH = 60.0;
        return distanceKm / vitesseMoyenneKmH;
    }

    public double getPrixBase() {
        return this.prixBase;
    }
}