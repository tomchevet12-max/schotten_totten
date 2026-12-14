package com.schottenTotten.controller;


import com.schottenTotten.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JeuNormal extends Jeu {

    public JeuNormal(Joueur joueurJ1, Joueur joueurJ2, Scanner scanner) {
        super(joueurJ1, joueurJ2, scanner);
    }

    public boolean PeutRevendiquer(Borne borne, int numjoueur) {
        return RevediquerBorne(List_Bornes, numjoueur, borne);
    }

    public int QuiGagne() {
        return Gagnant(List_Bornes);
    }

    public static boolean SuiteCouleur(List<Carte> cartes) {

        if (Suite(cartes) && Couleur(cartes)){
            return true;
        }

        return false;
    }



    public static boolean Brelan(List<Carte> cartes) {

        if (cartes.size() != 3) {
            return false;
        }

        Carte carte1 = cartes.get(0);
        Carte carte2 = cartes.get(1);
        Carte carte3 = cartes.get(2);

        if (carte1.getValeur() == carte2.getValeur() && carte2.getValeur() == carte3.getValeur()) {
            return true;
        }

        return false;
    }

    
    public static boolean Couleur(List<Carte> cartes)
    {
        if (cartes.size() != 3) {
            return false;
        }
        
        String couleur1 = cartes.get(0).getCouleur();
        String couleur2 = cartes.get(1).getCouleur();
        String couleur3 = cartes.get(2).getCouleur();
        
        if (couleur1.equals(couleur2)  && couleur2.equals(couleur3)) {
            return true;
        } 
        
        return false;
    }
    
    public static boolean Suite(List<Carte> cartes)
    {
        if (cartes.size() != 3) {
            return false;
        }

        int valeur1 = cartes.get(0).getValeur();
        int valeur2 = cartes.get(1).getValeur();
        int valeur3 = cartes.get(2).getValeur();

        int max = Math.max(valeur1, Math.max(valeur2, valeur3));
        int min = Math.min(valeur1, Math.min(valeur2, valeur3));

        if (max - min == 2 && valeur1 != valeur2 && valeur1 != valeur3 && valeur2 != valeur3)
        {
            return true;
        }

        return false;
    }


    public static int RangCombinaison(List<Carte> cartes) {

        if (cartes.size() != 3) {
            return 0;
        }
    
        if (SuiteCouleur(cartes)) {
            return 5;
        }
    
        if (Brelan(cartes)) {
            return 4;
        }
    
        if (Couleur(cartes)) {
            return 3;
        }
    
        if (Suite(cartes)) {
            return 2;
        }
    
        return 1;
    }

    public static int ComparerCombinaisons(List<Carte> cartesJ1, List<Carte> cartesJ2) {

        if (cartesJ1.size() != 3 || cartesJ2.size() != 3) {
            return 0;
        }

        int rangJ1 = RangCombinaison(cartesJ1);
        int rangJ2 = RangCombinaison(cartesJ2);
    
        if (rangJ1 > rangJ2) {
            return 1;
        }
    
        if (rangJ2 > rangJ1) {
            return 2;
        }

        if (rangJ1 == rangJ2)
        {
            int valeur11 = cartesJ1.get(0).getValeur();
            int valeur12 = cartesJ1.get(1).getValeur();
            int valeur13 = cartesJ1.get(2).getValeur();

            int valeur21 = cartesJ2.get(0).getValeur();
            int valeur22 = cartesJ2.get(1).getValeur();
            int valeur23 = cartesJ2.get(2).getValeur();

            int sommeJ1 = valeur11 + valeur12 + valeur13;
            int sommeJ2 = valeur21 + valeur22 + valeur23;

            if (sommeJ1 > sommeJ2){
                return 1;
            }

            if (sommeJ2 > sommeJ1){
                return 2;
            }
        }
    
        return 0;
    }

    public static List<Carte> CarteJouees(List<Borne> bornes){

        List<Carte> Liste_deja_joue = new ArrayList<>();
        for (Borne borne : bornes){
            Liste_deja_joue.addAll(borne.getCartesJ1());
            Liste_deja_joue.addAll(borne.getCartesJ2());
        }
        return Liste_deja_joue;

    }

    // Toutes les cartes qui ne sont pas encore posées sur une borne
    public static List<Carte> CartesRestantes(List<Borne> bornes){

        List<Carte> restantes = Carte.Pioche();
        List<Carte> jouees = CarteJouees(bornes);

        for (Carte jouee : jouees){
            for (int i = 0; i < restantes.size(); i++){
                Carte carte = restantes.get(i);
                if (carte.getValeur() == jouee.getValeur() && carte.getCouleur().equals(jouee.getCouleur())){
                    restantes.remove(i);
                    break;
                }
            }
        }
        return restantes;
    }

    // Renvoie true si l'adversaire bat le joueur avec cette combinaison
    public static boolean AdversaireGagne(List<Carte> cartesJoueur, List<Carte> cartesAdverse, int numjoueur){

        int resultat;
        if (numjoueur == 1){
            resultat = ComparerCombinaisons(cartesJoueur, cartesAdverse);
        }
        else{
            resultat = ComparerCombinaisons(cartesAdverse, cartesJoueur);
        }

        int adversaire = 3 - numjoueur;
        if (resultat == adversaire){
            return true;
        }
        return false;
    }

    public static boolean RevediquerBorne(List<Borne> bornes, int numjoueur, Borne borne){

        List<Carte> cartesJoueur;
        List<Carte> cartesAdverse;

        if (numjoueur == 1){
            cartesJoueur = borne.getCartesJ1();
            cartesAdverse = borne.getCartesJ2();
        }
        else{
            cartesJoueur = borne.getCartesJ2();
            cartesAdverse = borne.getCartesJ1();
        }

        if (cartesJoueur.size() != 3){
            return false;
        }

        // L'adversaire a 3 cartes : on compare, et en cas d'égalité le premier qui a fini gagne
        if (cartesAdverse.size() == 3){
            if (AdversaireGagne(cartesJoueur, cartesAdverse, numjoueur)){
                return false;
            }
            int resultat = ComparerCombinaisons(borne.getCartesJ1(), borne.getCartesJ2());
            if (resultat == numjoueur){
                return true;
            }
            if (resultat == 0 && borne.getPremierComplet() == numjoueur){
                return true;
            }
            return false;
        }

        // L'adversaire n'a pas fini : on teste toutes les cartes qu'il pourrait encore poser
        List<Carte> restantes = CartesRestantes(bornes);
        int manque = 3-cartesAdverse.size();

        for (int i = 0; i < restantes.size(); i++){

            if (manque == 1){
                List<Carte> test = new ArrayList<>(cartesAdverse);
                test.add(restantes.get(i));
                if (AdversaireGagne(cartesJoueur, test, numjoueur)){
                    return false;
                }
            }
            else{
                for (int j = i + 1; j < restantes.size(); j++){
                    if (manque == 2){
                        List<Carte> test = new ArrayList<>(cartesAdverse);
                        test.add(restantes.get(i));
                        test.add(restantes.get(j));
                        if (AdversaireGagne(cartesJoueur, test, numjoueur)){
                            return false;
                        }
                    }
                    else{
                        for (int k = j + 1; k < restantes.size(); k++){
                            List<Carte> test = new ArrayList<>(cartesAdverse);
                            test.add(restantes.get(i));
                            test.add(restantes.get(j));
                            test.add(restantes.get(k));
                            if (AdversaireGagne(cartesJoueur, test, numjoueur)){
                                return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    public static int Gagnant(List<Borne> bornes){

        int bornesJ1 = 0;
        int bornesJ2 = 0;
        int suiteJ1 = 0;
        int suiteJ2 = 0;

        for (Borne borne : bornes){

            if (borne.getProprietaire() == 1){
                bornesJ1++;
                suiteJ1++;
                suiteJ2 = 0;
            }
            else if (borne.getProprietaire() == 2){
                bornesJ2++;
                suiteJ2++;
                suiteJ1 = 0;
            }
            else{
                suiteJ1 = 0;
                suiteJ2 = 0;
            }

            if (bornesJ1 == 5 || suiteJ1 == 3){
                return 1;
            }
            if (bornesJ2 == 5 || suiteJ2 == 3){
                return 2;
            }
        }

        return 0;
    }
}