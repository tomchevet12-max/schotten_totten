package com.schottenTotten.controller;

import com.schottenTotten.model.*;

import java.util.ArrayList;
import java.util.List;

public class TestRevendication {

    public static void Poser(Borne borne, int joueur, int valeur, String couleur) {
        borne.AjouterCarte(joueur, new Carte(valeur, couleur));
    }

    public static void Verifier(String nom, boolean attendu, boolean obtenu) {
        if (attendu == obtenu) {
            System.out.println("OK     : " + nom);
        }
        else {
            System.out.println("ERREUR : " + nom + " (attendu " + attendu + ", obtenu " + obtenu + ")");
        }
    }

    public static void main(String[] args) {

        // Test 1 : J1 a un brelan, J2 n'a rien, les deux ont 3 cartes
        Borne borne1 = new Borne(1);
        List<Borne> bornes1 = new ArrayList<>();
        bornes1.add(borne1);
        Poser(borne1, 1, 5, "Rouge");
        Poser(borne1, 1, 5, "Vert");
        Poser(borne1, 1, 5, "Bleu");
        Poser(borne1, 2, 1, "Rouge");
        Poser(borne1, 2, 3, "Vert");
        Poser(borne1, 2, 8, "Bleu");
        Verifier("Test 1 : J1 brelan contre rien, J1 revendique", true, JeuNormal.RevediquerBorne(bornes1, 1, borne1));
        Verifier("Test 1 : J1 brelan contre rien, J2 revendique", false, JeuNormal.RevediquerBorne(bornes1, 2, borne1));

        // Test 2 : le joueur n'a que 2 cartes
        Borne borne2 = new Borne(2);
        List<Borne> bornes2 = new ArrayList<>();
        bornes2.add(borne2);
        Poser(borne2, 1, 5, "Rouge");
        Poser(borne2, 1, 6, "Rouge");
        Verifier("Test 2 : J1 a seulement 2 cartes", false, JeuNormal.RevediquerBorne(bornes2, 1, borne2));

        // Test 3 : brelan de 9, J2 n'a rien posé mais pourrait faire une suite couleur
        Borne borne3 = new Borne(3);
        List<Borne> bornes3 = new ArrayList<>();
        bornes3.add(borne3);
        Poser(borne3, 1, 9, "Rouge");
        Poser(borne3, 1, 9, "Vert");
        Poser(borne3, 1, 9, "Bleu");
        Verifier("Test 3 : brelan de 9, J2 peut encore faire mieux", false, JeuNormal.RevediquerBorne(bornes3, 1, borne3));

        // Test 4 : suite couleur 7 8 9, personne ne peut faire mieux (au mieux égalité, J1 a fini en premier)
        Borne borne4 = new Borne(4);
        List<Borne> bornes4 = new ArrayList<>();
        bornes4.add(borne4);
        Poser(borne4, 1, 7, "Rouge");
        Poser(borne4, 1, 8, "Rouge");
        Poser(borne4, 1, 9, "Rouge");
        Verifier("Test 4 : suite couleur 7 8 9, J2 ne peut pas gagner", true, JeuNormal.RevediquerBorne(bornes4, 1, borne4));

        // Test 5 : égalité parfaite (somme 12 des deux côtés), J1 a fini en premier
        Borne borne5 = new Borne(5);
        List<Borne> bornes5 = new ArrayList<>();
        bornes5.add(borne5);
        Poser(borne5, 1, 2, "Rouge");
        Poser(borne5, 1, 4, "Vert");
        Poser(borne5, 1, 6, "Bleu");
        Poser(borne5, 2, 1, "Doré");
        Poser(borne5, 2, 5, "Violet");
        Poser(borne5, 2, 6, "Marron");
        Verifier("Test 5 : égalité, J1 a fini le premier, J1 revendique", true, JeuNormal.RevediquerBorne(bornes5, 1, borne5));
        Verifier("Test 5 : égalité, J1 a fini le premier, J2 revendique", false, JeuNormal.RevediquerBorne(bornes5, 2, borne5));
    }
}