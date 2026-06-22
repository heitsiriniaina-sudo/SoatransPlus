package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DepartTest {

    private Vehicule vehicule;
    private Trajet trajet;
    private Depart depart;

    @BeforeEach
    void setUp() {
        vehicule = new Vehicule(UUID.randomUUID(), "1234 TBA", 10, "Standard");
        trajet = new Trajet(UUID.randomUUID(), "Tana", "Tamatave", 350.0, 20000.0);
        depart = new Depart(UUID.randomUUID(), trajet, LocalDateTime.now(), 10,
                StatutDepart.PLANIFIE, vehicule);
    }

    @Test
    void reduirePlaces_diminueLeNombreDePlaces() {
        boolean resultat = depart.reduirePlaces(3);

        assertTrue(resultat);
        assertEquals(7, depart.getPlacesDisponibles());
    }

    @Test
    void reduirePlaces_refuseSiDemandeSuperieureAuDisponible() {
        boolean resultat = depart.reduirePlaces(15);

        assertFalse(resultat);
        assertEquals(10, depart.getPlacesDisponibles());
    }

    @Test
    void reduirePlaces_passeLeStatutACompletQuandPlusAucunePlace() {
        depart.reduirePlaces(10);

        assertEquals(StatutDepart.COMPLET, depart.getStatut());
        assertEquals(0, depart.getPlacesDisponibles());
    }

    @Test
    void augmenterPlaces_remetLeStatutAPlanifieSiEtaitComplet() {
        depart.reduirePlaces(10);
        depart.augmenterPlaces(2);

        assertEquals(StatutDepart.PLANIFIE, depart.getStatut());
        assertEquals(2, depart.getPlacesDisponibles());
    }

    @Test
    void tauxRemplissage_calculeLePourcentageCorrect() {
        depart.reduirePlaces(3);

        assertEquals(30.0, depart.tauxRemplissage(), 0.01);
    }

    @Test
    void tauxRemplissage_estZeroQuandAucunePlaceVendue() {
        assertEquals(0.0, depart.tauxRemplissage(), 0.01);
    }
}