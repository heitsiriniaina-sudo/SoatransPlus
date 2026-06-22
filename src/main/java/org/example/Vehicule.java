package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Vehicule {
    private UUID id;
    private String immatriculation;
    private int capacite;
    private String type;

    public boolean estDisponible(LocalDate date, java.util.List<Depart> departsExistants) {
        for (Depart depart : departsExistants) {
            if (depart.getVehicule().getId().equals(this.id)
                    && depart.getDateHeure().toLocalDate().equals(date)) {
                return false;
            }
        }
        return true;
    }
}