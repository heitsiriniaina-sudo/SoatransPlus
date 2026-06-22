package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Paiement {
    private UUID id;
    private double montant;
    private MethodePaiement methode;
    private StatutPaiement statut;
    private LocalDateTime dateHeure;
    private Reservation reservation;

    public boolean effectuer() {
        boolean succes = switch (methode) {
            case MOBILE_MONEY -> traiterMobileMoney();
            case CARTE -> traiterCarte();
            case CASH -> traiterCash();
        };

        if (succes) {
            this.statut = StatutPaiement.REUSSI;
            this.reservation.confirmer();
        } else {
            this.statut = StatutPaiement.ECHOUE;
        }
        return succes;
    }

    public StatutPaiement verifierStatut() {
        return this.statut;
    }

    private boolean traiterMobileMoney() {
        return true;
    }

    private boolean traiterCarte() {
        return true;
    }

    private boolean traiterCash() {
        return true;
    }
}
