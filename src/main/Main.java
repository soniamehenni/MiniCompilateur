/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;


import lexical.Analyseur_lexical;
import lexical.TOKEN;
import parser.Analyseur_syntaxique;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {

        String chemin = "src/fichiertxt/fichier.txt"; // fichier à analyser
        StringBuilder codeBuilder = new StringBuilder();

        // Lecture du fichier
        try (BufferedReader br = new BufferedReader(new FileReader(chemin))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                codeBuilder.append(ligne).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            return;
        }

        System.out.println("---- LANCEMENT DE L'ANALYSE LEXICALE ----");

        // Analyse lexicale
        Analyseur_lexical lexer = new Analyseur_lexical(codeBuilder.toString());
        List<TOKEN> tokens = lexer.Analyser();

        System.out.println("---- LISTE DES TOKENS ----");
        for (TOKEN t : tokens) {
            System.out.println("Lexeme : " + t.getLexeme() +
                    "   |   Type : " + t.getTYPETOKEN());
        }

        System.out.println("---- LANCEMENT DE L'ANALYSE SYNTAXIQUE ----");

        // Analyse syntaxique
        Analyseur_syntaxique parser = new Analyseur_syntaxique(tokens);
        parser.analyser();

        System.out.println("---- FIN ----");
    }
}