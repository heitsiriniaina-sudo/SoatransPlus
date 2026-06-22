package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ReservationIntegrationTest {

    private Client client;
    private Depart depart;
    private Trajet trajet;

    @BeforeEach
    void setUp() {
        trajet = new Trajet(UUID.randomUUID(), "Tana", "Fianarantsoa", 410.0, 25000.0);
        Vehicule vehicule = new Vehicule(UUID.randomUUID(), "9999 TBA", 10, "VIP");
        depart = new Depart(UUID.randomUUID(), trajet, LocalDateTime.now(), 5,
                StatutDepart.PLANIFIE, vehicule);
        client = new Client(UUID.randomUUID(), "Hery", "hery@mail.com", "secret", "0331112233");
    }

    @Test
    void reserverPlace_reduitBienLesPlacesDuDepartLie() {
        client.reserverPlace(depart, 2);

        assertEquals(3, depart.getPlacesDisponibles());
    }

    @Test
    void reserverPlace_refuseSiPasAssezDePlaces() {
        assertThrows(IllegalStateException.class, () -> client.reserverPlace(depart, 10));
    }

    @Test
    void reserverPlace_refuseSiDepartNonPlanifie() {
        depart.setStatut(StatutDepart.ANNULE);

        assertThrows(IllegalStateException.class, () -> client.reserverPlace(depart, 1));
    }

    @Test
    void annulerReservation_redonneLesPlacesAuDepart() {
        Reservation reservation = client.reserverPlace(depart, 2);
        assertEquals(3, depart.getPlacesDisponibles());

        client.annulerReservation(reservation);

        assertEquals(5, depart.getPlacesDisponibles());
        assertEquals(StatutReservation.ANNULEE, reservation.getStatut());
    }

    @Test
    void paiementReussi_confirmeAutomatiquementLaReservation() {
        Reservation reservation = client.reserverPlace(depart, 1);
        Paiement paiement = new Paiement(UUID.randomUUID(), reservation.getMontant(),
                MethodePaiement.MOBILE_MONEY, StatutPaiement.EN_COURS,
                LocalDateTime.now(), reservation);

        paiement.effectuer();

        assertEquals(StatutPaiement.REUSSI, paiement.getStatut());
        assertEquals(StatutReservation.CONFIRMEE, reservation.getStatut());
    }
}