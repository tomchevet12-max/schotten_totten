package com.schottenTotten.ai;

import com.schottenTotten.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Robot extends Joueur {

    private Random hasard = new Random();

    public Robot(int numeroJoueur, String pseudo) {
        super(numeroJoueur, pseudo);
    }

    public int ChoisirCarte(List<Carte> main, Scanner scanner) {
        return hasard.nextInt(main.size()) + 1;
    }

    public int ChoisirBorne(List<Borne> bornes, Scanner scanner) {

        List<Integer> possibles = new ArrayList<>();
        for (int i = 0; i < bornes.size(); i++) {
            if (BorneJouable(bornes.get(i))) {
                possibles.add(i + 1);
            }
        }
        return possibles.get(hasard.nextInt(possibles.size()));
    }
}