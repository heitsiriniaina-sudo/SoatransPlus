package org.example;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Statistique {
    private List<Reservation> toutesLesReservations;

    public Statistique(List<Reservation> toutesLesReservations) {
        this.toutesLesReservations = toutesLesReservations;
    }

    public double revenuTotal(LocalDate debut, LocalDate fin) {
        return toutesLesReservations.stream()
                .filter(r -> r.getStatut() == StatutReservation.CONFIRMEE)
                .filter(r -> !r.getDateCreation().toLocalDate().isBefore(debut)
                        && !r.getDateCreation().toLocalDate().isAfter(fin))
                .mapToDouble(Reservation::getMontant)
                .sum();
    }

    public List<Map.Entry<Trajet, Integer>> trajetsPopulaires(LocalDate debut, LocalDate fin, int top) {
        Map<Trajet, Integer> compteur = new HashMap<>();

        for (Reservation r : toutesLesReservations) {
            boolean confirmee = r.getStatut() == StatutReservation.CONFIRMEE;
            boolean dansPeriode = !r.getDateCreation().toLocalDate().isBefore(debut)
                    && !r.getDateCreation().toLocalDate().isAfter(fin);

            if (confirmee && dansPeriode) {
                Trajet trajet = r.getDepart().getTrajet();
                compteur.merge(trajet, r.getNbPlaces(), Integer::sum);
            }
        }

        return compteur.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(top)
                .collect(Collectors.toList());
    }

    public double tauxRemplissageMoyen(Trajet trajet, LocalDate debut, LocalDate fin) {
        List<Depart> departsDuTrajet = toutesLesReservations.stream()
                .map(Reservation::getDepart)
                .filter(d -> d.getTrajet().equals(trajet))
                .filter(d -> !d.getDateHeure().toLocalDate().isBefore(debut)
                        && !d.getDateHeure().toLocalDate().isAfter(fin))
                .distinct()
                .collect(Collectors.toList());

        if (departsDuTrajet.isEmpty()) {
            return 0;
        }

        return departsDuTrajet.stream()
                .mapToDouble(Depart::tauxRemplissage)
                .average()
                .orElse(0);
    }
}