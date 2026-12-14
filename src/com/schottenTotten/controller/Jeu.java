package com.schottenTotten.controller;

import com.schottenTotten.model.*;
import com.schottenTotten.view.*;
import com.schottenTotten.ai.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Jeu {

    protected List<Carte> pioche;
    protected List<Carte> mainJ1;
    protected List<Carte> mainJ2;
    protected List<Borne> List_Bornes;
    protected Joueur joueurJ1;
    protected Joueur joueurJ2;
    protected Scanner scanner;

    public Jeu(Joueur joueurJ1, Joueur joueurJ2, Scanner scanner) {

        this.joueurJ1 = joueurJ1;
        this.joueurJ2 = joueurJ2;
        this.scanner = scanner;

        this.pioche = Carte.Pioche();
        this.mainJ1 = Joueur.MainJoueur(pioche);
        this.mainJ2 = Joueur.MainJoueur(pioche);

        this.List_Bornes = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            List_Bornes.add(new Borne(i));
        }
    }

    // Chaque variante définit ses propres règles
    public abstract boolean PeutRevendiquer(Borne borne, int numjoueur);
    public abstract int QuiGagne();

    public void Jouer() {

        System.out.println("Bienvenue " + joueurJ1.getPseudo() + ", vous êtes le joueur 1");
        System.out.println("Bienvenue " + joueurJ2.getPseudo() + ", vous êtes le joueur 2");
        System.out.println("Nombre de cartes dans la pioche : " + pioche.size());

        int gagnant = 0;
        int passes = 0; // nombre de tours passés à la suite

        while (gagnant == 0 && passes < 2)
        {
            System.out.println("Tour de " + joueurJ1.getPseudo());
            if (Tour(joueurJ1, mainJ1)) {
                passes = 0;
            }
            else {
                passes++;
            }
            gagnant = QuiGagne();

            if (gagnant == 0 && passes < 2)
            {
                System.out.println("Tour de " + joueurJ2.getPseudo());
                if (Tour(joueurJ2, mainJ2)) {
                    passes = 0;
                }
                else {
                    passes++;
                }
                gagnant = QuiGagne();
            }
        }

        Affichage.AfficherBornes(List_Bornes);

        // Si personne ne peut plus jouer, le joueur avec le plus de bornes gagne
        if (gagnant == 0)
        {
            gagnant = PlusDeBornes();
        }

        if (gagnant == 1)
        {
            System.out.println("Victoire de " + joueurJ1.getPseudo() + " !");
        }
        else if (gagnant == 2)
        {
            System.out.println("Victoire de " + joueurJ2.getPseudo() + " !");
        }
        else
        {
            System.out.println("Égalité !");
        }
    }

    // Renvoie true si le joueur a posé une carte, false s'il a passé son tour
    public boolean Tour(Joueur joueur, List<Carte> main) {

        Affichage.AfficherBornes(List_Bornes);

        boolean peutJouer = false;
        for (Borne borne : List_Bornes) {
            if (joueur.BorneJouable(borne)) {
                peutJouer = true;
            }
        }

        boolean aJoue = false;

        if (peutJouer && !main.isEmpty()) {

            int choix_carte = joueur.ChoisirCarte(main, scanner);
            int choix_borne = joueur.ChoisirBorne(List_Bornes, scanner);

            Carte carteChoisie = main.get(choix_carte - 1);
            Borne borneChoisie = List_Bornes.get(choix_borne - 1);

            System.out.println(joueur.getPseudo() + " joue " + carteChoisie.getValeur() + " " + carteChoisie.getCouleur() + " sur la borne " + choix_borne);

            joueur.PoserCarte(borneChoisie, carteChoisie, main, pioche);
            aJoue = true;
        }
        else {
            System.out.println(joueur.getPseudo() + " ne peut pas jouer et passe son tour");
        }

        // La revendication se fait dans tous les cas, même si le joueur a passé
        RevendiquerBornes(joueur);

        System.out.println("Nombre de cartes dans la pioche : " + pioche.size());

        return aJoue;
    }

public void RevendiquerBornes(Joueur joueur) {

    for (int i = 0; i < List_Bornes.size(); i++) {
        Borne borne = List_Bornes.get(i);

        if (borne.getProprietaire() == 0 && PeutRevendiquer(borne, joueur.getNumeroJoueur())) {
            borne.setProprietaire(joueur.getNumeroJoueur());
            System.out.println(joueur.getPseudo() + " revendique la borne " + (i + 1) + " !");
        }
    }
}

// Renvoie 1 ou 2 pour le joueur qui a le plus de bornes, 0 en cas d'égalité
public int PlusDeBornes() {

    int bornesJ1 = 0;
    int bornesJ2 = 0;

    for (Borne borne : List_Bornes) {
        if (borne.getProprietaire() == 1) {
            bornesJ1++;
        }
        if (borne.getProprietaire() == 2) {
            bornesJ2++;
        }
    }

    if (bornesJ1 > bornesJ2) {
        return 1;
    }
    if (bornesJ2 > bornesJ1) {
        return 2;
    }
    return 0;
}

    public static Joueur CreerJoueur(int numero, Scanner scanner) {

        System.out.print("Joueur " + numero + " : 1 = humain, 2 = robot ? ");
        String type = scanner.nextLine();

        if (type.trim().equals("2")) {
            return new Robot(numero, "Robot" + numero);
        }

        System.out.print("Entrez votre pseudo J" + numero + " : ");
        String pseudo = scanner.nextLine();
        return new Human(numero, pseudo);
    }

    public static String ChoisirVariante(Scanner scanner) {

        while (true) {
            System.out.println("Choisissez la variante :");
            System.out.println("1 : normale");
            System.out.print("Votre choix ? ");
            String saisie = scanner.nextLine().trim();

            if (saisie.equals("1")) {
                return "normal";
            }
            System.out.println("Choix invalide, recommencez.");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String variante = ChoisirVariante(scanner);
        Joueur joueurJ1 = CreerJoueur(1, scanner);
        Joueur joueurJ2 = CreerJoueur(2, scanner);

        Jeu jeu = JeuFactory.CreerJeu(variante, joueurJ1, joueurJ2, scanner);
        jeu.Jouer();
    }
}