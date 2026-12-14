package com.schottenTotten.model;

import com.schottenTotten.model.Carte;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public abstract class Joueur{

    private int numeroJoueur;
    private String pseudo;

    public Joueur(int numeroJoueur, String pseudo) {
        this.numeroJoueur = numeroJoueur;
        this.pseudo = pseudo;
    }

    public int getNumeroJoueur() {
        return numeroJoueur;
    }

    public static List<Carte> MainJoueur(List<Carte> pioche) {
        if (pioche.size() < 6) {
        throw new IllegalArgumentException("Pas assez de cartes dans la pioche");
        }

        List<Carte> main = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            Carte carte = pioche.remove(0);
            main.add(carte);
        }

        return main;

    }

    public void PoserCarte(Borne borne, Carte carte, List<Carte> main, List<Carte> pioche) {

        if (!main.contains(carte)) {
            throw new IllegalArgumentException("Cette carte n'est pas dans la main du joueur");
        }
    
        borne.AjouterCarte(numeroJoueur, carte);
    
        main.remove(carte);
    
        if (!pioche.isEmpty()) {
            Carte nouvelleCarte = pioche.remove(0);
            main.add(nouvelleCarte);
        }
    }

    public String getPseudo() {
        return pseudo;
    }

    // Renvoient le numéro choisi, à partir de 1
    public abstract int ChoisirCarte(List<Carte> main, Scanner scanner);
    public abstract int ChoisirBorne(List<Borne> bornes, Scanner scanner);

    // Une borne est jouable si elle n'est pas revendiquée et que mon côté n'est pas plein
    public boolean BorneJouable(Borne borne) {
        if (borne.getProprietaire() != 0) {
            return false;
        }
        if (numeroJoueur == 1 && borne.getCartesJ1().size() >= 3) {
            return false;
        }
        if (numeroJoueur == 2 && borne.getCartesJ2().size() >= 3) {
            return false;
        }
        return true;
    }


    

}