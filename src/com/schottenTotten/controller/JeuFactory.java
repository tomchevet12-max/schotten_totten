package com.schottenTotten.controller;

import com.schottenTotten.model.*;

import java.util.Scanner;

public class JeuFactory {

    public static Jeu CreerJeu(String variante, Joueur joueurJ1, Joueur joueurJ2, Scanner scanner) {

        if (variante.equals("normal")) {
            return new JeuNormal(joueurJ1, joueurJ2, scanner);
        }

        throw new IllegalArgumentException("Variante inconnue : " + variante);
    }
}