/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parser;

import lexical.TOKEN;
import lexical.TOKEN.TYPETOKEN;
import java.util.List;
import lexical.Analyseur_lexical;
import java.io.*;

 
public class Analyseur_syntaxique {

    private List<TOKEN> tokens;
    private int i = 0; // position dans la liste des tokens
    private boolean erreurDetectee = false;

    public Analyseur_syntaxique(List<TOKEN> tokens) {
        this.tokens = tokens;
    }

    //  Méthode principale pour lancer l'analyse
    public void analyser() {
        programme();
        if (!erreurDetectee) {
            System.out.println("Analyse syntaxique terminée : pas d'erreurs !");
        }
    }

    // PROGRAMME → LISTE_DECLARATIONS LISTE_INSTRUCTIONS EOF
    private void programme() {
        listeDeclarations();
        listeInstructions();
        while (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.NEWLINE ||
       currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.INDENT ||
       currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.DEDENT) {
    avancer();
}

if (currentToken().getTYPETOKEN() != TOKEN.TYPETOKEN.EOF) {
    afficherErreur("Fin du fichier attendue !");
}
    }

    // LISTE_DECLARATIONS → DECLARATION LISTE_DECLARATIONS | ε
    private void listeDeclarations() {
        while (isDeclaration(currentToken())) {
            declaration();
        }
    }

    private boolean isDeclaration(TOKEN t) {
        return t.getTYPETOKEN() == TOKEN.TYPETOKEN.CLASSE ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.DEF ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER;
    }

    // DECLARATION → CLASS_DECLARATION | METHOD_DECLARATION | VARIABLE_DECLARATION
    private void declaration() {
        TOKEN t = currentToken();
        if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.CLASSE) {
            classDeclaration();
        } else if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.DEF) {
            methodDeclaration();
        } else if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            variableDeclaration();
        } else {
            afficherErreur("Déclaration invalide : " + t.getLexeme());
            avancer();
        }
    }

    private void classDeclaration() {
        avancer(); // consomme 'class'
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            avancer();
        } else {
            afficherErreur("Nom de classe attendu !");
        }
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.LPAREN) {
            avancer();
            if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.RPAREN) {
                avancer();
            } else {
                afficherErreur("')' attendu pour la classe !");
            }
        }
    }

    private void methodDeclaration() {
        avancer(); // consomme 'def'
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            avancer();
        } else {
            afficherErreur("Nom de méthode attendu !");
        }
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.LPAREN) {
            avancer();
            // Ignorer les paramètres pour simplifier
            if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.RPAREN) {
                avancer();
            } else {
                afficherErreur("')' attendu après paramètres !");
            }
        } else {
            afficherErreur("'(' attendu après nom de méthode !");
        }
    }

    private void variableDeclaration() {
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            avancer();
            if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.EQUALS) {
                avancer();
                expression();
            } else {
                afficherErreur("'=' attendu après variable !");
            }
        }
    }

    // LISTE_INSTRUCTIONS → INSTRUCTION LISTE_INSTRUCTIONS | ε
    private void listeInstructions() {
        // Ignorer les NEWLINE / INDENT / DEDENT initiaux
        while (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.NEWLINE ||
               currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.INDENT ||
               currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.DEDENT) {
            avancer();
        }
        while (isInstruction(currentToken())) {
            instruction();
            // Ignorer les NEWLINE / INDENT / DEDENT après chaque instruction
            while (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.NEWLINE ||
                   currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.INDENT ||
                   currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.DEDENT) {
                avancer();
            }
        }
    }

    private boolean isInstruction(TOKEN t) {
        return t.getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.NUMBER ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.CHAINE;
    }

    // INSTRUCTION → TERNAIRE_INSTRUCTION | AFFECTATION | COMPARAISON
    private void instruction() {
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            TOKEN next = peekToken(1);
            if (next != null && next.getTYPETOKEN() == TOKEN.TYPETOKEN.QMARK) {
                ternaireInstruction();
            } else {
                affectationOuComparaison();
            }
        } else {
            expression(); // expression seule
        }
    }

    // TERNAIRE_INSTRUCTION → EXPRESSION '?' EXPRESSION ':' EXPRESSION
    private void ternaireInstruction() {
        expression(); // condition
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.QMARK) {
            avancer();
        } else {
            afficherErreur("'?' attendu pour opérateur ternaire");
        }
        expression(); // valeur si vrai
        if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.COLON) {
            avancer();
        } else {
            afficherErreur("':' attendu pour opérateur ternaire");
        }
        expression(); // valeur si faux
    }

    // AFFECTATION → IDENTIFIER '=' EXPRESSION
    private void affectationOuComparaison() {
        TOKEN t = currentToken();
        if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER) {
            avancer();
            if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.EQUALS) {
                avancer();
                expression();
            } else if (isComparateur(currentToken())) {
                comparaison();
            } else {
                afficherErreur("Affectation ou comparaison attendue après " + t.getLexeme());
            }
        }
    }

    private void comparaison() {
        expression();
        if (isComparateur(currentToken())) {
            avancer();
            expression();
        } else {
            afficherErreur("Comparateur attendu !");
        }
    }

    private boolean isComparateur(TOKEN t) {
        return t.getTYPETOKEN() == TOKEN.TYPETOKEN.EQEQ ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.NEQ ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.LT ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.GT ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.LTE ||
               t.getTYPETOKEN() == TOKEN.TYPETOKEN.GTE;
    }

    // EXPRESSION → IDENTIFIER | NUMBER | CHAINE | '(' EXPRESSION ')' | EXPRESSION ARITH_OP EXPRESSION
    private void expression() {
        TOKEN t = currentToken();
        if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.IDENTIFIER ||
            t.getTYPETOKEN() == TOKEN.TYPETOKEN.NUMBER ||
            t.getTYPETOKEN() == TOKEN.TYPETOKEN.CHAINE) {
            avancer();
        } else if (t.getTYPETOKEN() == TOKEN.TYPETOKEN.LPAREN) {
            avancer();
            expression();
            if (currentToken().getTYPETOKEN() == TOKEN.TYPETOKEN.RPAREN) {
                avancer();
            } else {
                afficherErreur("')' attendu après expression entre parenthèses");
            }
        } else {
            afficherErreur("Expression attendue mais trouvé : " + t.getLexeme());
            avancer();
        }
    }

    // Gestion des erreurs
    private void afficherErreur(String msg) {
        System.out.println("Erreur syntaxique : " + msg + " (token : " + currentToken().getLexeme() + ")");
        erreurDetectee = true;
        avancer(); // continue après l'erreur
    }

    private TOKEN currentToken() {
        if (i < tokens.size()) return tokens.get(i);
        return new TOKEN("EOF", TOKEN.TYPETOKEN.EOF);
    }

    private TOKEN peekToken(int offset) {
        int index = i + offset;
        if (index < tokens.size()) return tokens.get(index);
        return null;
    }

    private void avancer() {
        i++;
    }

   
}