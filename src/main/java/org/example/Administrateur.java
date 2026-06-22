package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Administrateur extends Utilisateur {
    private int niveauAcces;

    public Administrateur(UUID id, String nom, String email, String motDePasse, int niveauAcces) {
        super(id, nom, email, motDePasse);
        this.niveauAcces = niveauAcces;
    }

    public Depart creerDepart(Trajet trajet, java.time.LocalDateTime dateHeure, Vehicule vehicule) {
        return new Depart(
                UUID.randomUUID(),
                trajet,
                dateHeure,
                vehicule.getCapacite(),
                StatutDepart.PLANIFIE,
                vehicule
        );
    }

    public double genererRapportRevenu(Statistique statistique, java.time.LocalDate debut, java.time.LocalDate fin) {
        return statistique.revenuTotal(debut, fin);
    }
}