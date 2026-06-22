package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {

    private Trajet trajet;
    private Depart depart;
    private Client client;
    private Reservation reservation;

    @BeforeEach
    void setUp() {
        trajet = new Trajet(UUID.randomUUID(), "Tana", "Antsirabe", 170.0, 15000.0);
        Vehicule vehicule = new Vehicule(UUID.randomUUID(), "5678 TBA", 16, "VIP");
        depart = new Depart(UUID.randomUUID(), trajet, LocalDateTime.now(), 16,
                StatutDepart.PLANIFIE, vehicule);
        client = new Client(UUID.randomUUID(), "Tsiry", "tsiry@mail.com", "motdepasse", "0341234567");
        reservation = new Reservation(UUID.randomUUID(), client, depart, 3, 45000.0,
                StatutReservation.EN_ATTENTE, LocalDateTime.now());
    }

    @Test
    void calculerMontant_multipliePrixParNombreDePlaces() {
        assertEquals(45000.0, reservation.calculerMontant(), 0.01);
    }

    @Test
    void confirmer_passeLeStatutAConfirmee() {
        boolean resultat = reservation.confirmer();

        assertTrue(resultat);
        assertEquals(StatutReservation.CONFIRMEE, reservation.getStatut());
    }

    @Test
    void confirmer_refuseSiDejaAnnulee() {
        reservation.annuler();
        boolean resultat = reservation.confirmer();

        assertFalse(resultat);
    }

    @Test
    void annuler_refuseSiDejaAnnulee() {
        reservation.annuler();
        boolean resultat = reservation.annuler();

        assertFalse(resultat);
    }
}