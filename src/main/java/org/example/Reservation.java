package org.example;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Reservation {
    private UUID id;
    private Client client;
    private Depart depart;
    private int nbPlaces;
    private double montant;
    private StatutReservation statut;
    private LocalDateTime dateCreation;
    private Paiement paiement;

    public Reservation(UUID id, Client client, Depart depart, int nbPlaces,
                       double montant, StatutReservation statut, LocalDateTime dateCreation) {
        this.id = id;
        this.client = client;
        this.depart = depart;
        this.nbPlaces = nbPlaces;
        this.montant = montant;
        this.statut = statut;
        this.dateCreation = dateCreation;
    }

    public boolean confirmer() {
        if (statut != StatutReservation.EN_ATTENTE) {
            return false;
        }
        statut = StatutReservation.CONFIRMEE;
        return true;
    }

    public boolean annuler() {
        if (statut == StatutReservation.ANNULEE) {
            return false;
        }
        statut = StatutReservation.ANNULEE;
        depart.augmenterPlaces(nbPlaces);

        if (paiement != null && paiement.getStatut() == StatutPaiement.REUSSI) {
        }
        return true;
    }

    public double calculerMontant() {
        return depart.getTrajet().getPrixBase() * nbPlaces;
    }
}
