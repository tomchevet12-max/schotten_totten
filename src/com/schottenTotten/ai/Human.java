package com.schottenTotten.ai;

import com.schottenTotten.model.*;
import com.schottenTotten.view.Affichage;

import java.util.List;
import java.util.Scanner;

public class Human extends Joueur {

    public Human(int numeroJoueur, String pseudo) {
        super(numeroJoueur, pseudo);
    }

    public int ChoisirCarte(List<Carte> main, Scanner scanner) {

        Affichage.AfficherMain(main);

        while (true) {
            System.out.print("Quelle carte voulez-vous poser ? ");
            String saisie = scanner.nextLine();
            try {
                int choix = Integer.parseInt(saisie.trim());
                if (choix >= 1 && choix <= main.size()) {
                    return choix;
                }
            } catch (NumberFormatException e) {
                // ce n'est pas un nombre, on redemande
            }
            System.out.println("Choix invalide, recommencez.");
        }
    }

    public int ChoisirBorne(List<Borne> bornes, Scanner scanner) {

        while (true) {
            System.out.print("Dans quelle borne voulez-vous la jouer ? ");
            String saisie = scanner.nextLine();
            try {
                int choix = Integer.parseInt(saisie.trim());
                if (choix >= 1 && choix <= bornes.size() && BorneJouable(bornes.get(choix - 1))) {
                    return choix;
                }
            } catch (NumberFormatException e) {
                // ce n'est pas un nombre, on redemande
            }
            System.out.println("Borne invalide (pleine ou déjà revendiquée), recommencez.");
        }
    }
}