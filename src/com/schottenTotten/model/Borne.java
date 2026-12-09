package com.schottenTotten.model;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.ArrayList;
import java.util.List;



public class Borne{
    private int numero;
    private List<Carte> cartesJ1;
    private List<Carte> cartesJ2;
    private int premierComplet = 0;
    private int proprietaire = 0;

    public int getPremierComplet() {
        return premierComplet;
    }

    public int getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(int proprietaire) {
        this.proprietaire = proprietaire;
    }

    public Borne(int numero) {
        this.numero = numero;
        this.cartesJ1 = new ArrayList<>();
        this.cartesJ2 = new ArrayList<>();
    }

    public List<Carte> getCartesJ1() {
        return cartesJ1;
    }
    
    public List<Carte> getCartesJ2() {
        return cartesJ2;
    }

    public void AjouterCarte(int numeroJoueur, Carte carte)
    {
        if (numeroJoueur == 1 && cartesJ1.size()<3) {
            cartesJ1.add(carte);
            if (cartesJ1.size() == 3 && premierComplet == 0) {
                premierComplet = 1;
            }
        }
        else if (numeroJoueur == 2 && cartesJ2.size()<3) {
            cartesJ2.add(carte);
            if (cartesJ2.size() == 3 && premierComplet == 0) {
                premierComplet = 2;
            }
        }
        else{
            throw new IllegalArgumentException("Impossible d'ajouter une carte sur cette borne");
        }
    }

    public void AfficherBorne() {

        System.out.println("Borne " + numero);
    
        System.out.println("Cartes du joueur 1 :");
        for (Carte carte : cartesJ1) {
            System.out.println(carte.getValeur() + " " + carte.getCouleur());
        }
    
        System.out.println("Cartes du joueur 2 :");
        for (Carte carte : cartesJ2) {
            System.out.println(carte.getValeur() + " " + carte.getCouleur());
        }

        if (proprietaire != 0) {
            System.out.println("Borne revendiquée par le joueur " + proprietaire);
        }
    }
    
}