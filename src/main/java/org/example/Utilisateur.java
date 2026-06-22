package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public abstract class Utilisateur {
    private UUID id;
    private String nom;
    private String email;
    private String motDePasse;

    public boolean seConnecter(String emailSaisi, String motDePasseSaisi){
        return this.email.equals(emailSaisi) && this.motDePasse.equals(motDePasseSaisi);
    }
}
