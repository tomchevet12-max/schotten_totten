package com.schottenTotten.view;
import com.schottenTotten.model.*;

import java.util.List;

public class Affichage{

    public static void  AfficherMain(List<Carte> mainJ)
    {
        for (int i = 0; i < mainJ.size(); i++) {
            Carte carte = mainJ.get(i);
            System.out.println((i + 1) + " : " + carte.getValeur() + " " + carte.getCouleur());
        }   
    }

    public static void AfficherBornes(List<Borne> bornes)
    {
        for (int i = 0; i < bornes.size(); i++) {
            Borne borne = bornes.get(i);
            System.out.print("Borne " + (i + 1) + " | J1 : " + TexteCartes(borne.getCartesJ1()) + "| J2 : " + TexteCartes(borne.getCartesJ2()));
            if (borne.getProprietaire() != 0) {
                System.out.print("| gagnée par J" + borne.getProprietaire());
            }
            System.out.println();
        }
    }

    public static String TexteCartes(List<Carte> cartes)
    {
        String texte = "";
        for (Carte carte : cartes) {
            texte = texte + "[" + carte.getValeur() + " " + carte.getCouleur() + "] ";
        }
        return texte;
    }
    
}