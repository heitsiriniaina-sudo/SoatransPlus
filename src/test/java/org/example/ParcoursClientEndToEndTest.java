package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ParcoursClientEndToEndTest {

    @Test
    void parcoursComplet_chercherReserverPayer() {
        Trajet trajet = new Trajet(UUID.randomUUID(), "Tana", "Tamatave", 350.0, 20000.0);
        Vehicule vehicule = new Vehicule(UUID.randomUUID(), "1010 TBA", 12, "VIP");
        Depart depart = new Depart(UUID.randomUUID(), trajet, LocalDateTime.now().plusDays(2),
                12, StatutDepart.PLANIFIE, vehicule);

        Client client = new Client(UUID.randomUUID(), "Mira", "mira@mail.com", "pass123", "0320001122");


        Reservation reservation = client.reserverPlace(depart, 1);
        assertEquals(StatutReservation.EN_ATTENTE, reservation.getStatut());
        assertEquals(11, depart.getPlacesDisponibles());


        Paiement paiement = new Paiement(UUID.randomUUID(), reservation.getMontant(),
                MethodePaiement.MOBILE_MONEY, StatutPaiement.EN_COURS,
                LocalDateTime.now(), reservation);
        paiement.effectuer();


        assertEquals(StatutPaiement.REUSSI, paiement.getStatut());
        assertEquals(StatutReservation.CONFIRMEE, reservation.getStatut());
        assertEquals(11, depart.getPlacesDisponibles());
        assertEquals(20000.0, reservation.getMontant(), 0.01);
    }

    @Test
    void parcoursAnnulation_libereLaPlaceApresAnnulation() {
        Trajet trajet = new Trajet(UUID.randomUUID(), "Tana", "Antsirabe", 170.0, 15000.0);
        Vehicule vehicule = new Vehicule(UUID.randomUUID(), "2020 TBA", 16, "Standard");
        Depart depart = new Depart(UUID.randomUUID(), trajet, LocalDateTime.now().plusDays(1),
                16, StatutDepart.PLANIFIE, vehicule);

        Client client = new Client(UUID.randomUUID(), "Joel", "joel@mail.com", "pass456", "0341239988");

        Reservation reservation = client.reserverPlace(depart, 2);
        assertEquals(14, depart.getPlacesDisponibles());

        client.annulerReservation(reservation);

        assertEquals(StatutReservation.ANNULEE, reservation.getStatut());
        assertEquals(16, depart.getPlacesDisponibles());
    }
}