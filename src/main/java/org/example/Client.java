package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Client extends Utilisateur {
    private String telephone;

    public Client(UUID id, String nom, String email, String motDePasse, String telephone) {
        super(id, nom, email, motDePasse);
        this.telephone = telephone;
    }

    public Reservation reserverPlace(Depart depart, int nbPlacesDemandees) {
        if (depart.getStatut() != StatutDepart.PLANIFIE) {
            throw new IllegalStateException("Ce depart n'est plus disponible");
        }
        if (depart.getPlacesDisponibles() < nbPlacesDemandees) {
            throw new IllegalStateException("Pas assez de places disponibles");
        }

        double montant = depart.getTrajet().getPrixBase() * nbPlacesDemandees;

        Reservation nouvelleReservation = new Reservation(
                UUID.randomUUID(),
                this,
                depart,
                nbPlacesDemandees,
                montant,
                StatutReservation.EN_ATTENTE,
                java.time.LocalDateTime.now()
        );

        depart.reduirePlaces(nbPlacesDemandees);

        return nouvelleReservation;
    }

    public boolean annulerReservation(Reservation reservation) {
        return reservation.annuler();
    }
}