/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lexical;

import java.util.List;
import java.util.ArrayList;
import java.io.*;

public class Analyseur_lexical {
    int i = 0;
    String code;
    String mot;
    int esp;
    int compteur;

    public Analyseur_lexical(String code) {
        this.code = code;
        this.i=0;
        compteur = 0;
        esp = 0;
        mot = "";
    }
    public boolean estplus(char c) {
        return c == '+';
    }
    public boolean estminus(char c) {
        return c == '-';
    }
    public void sauterBlanc() {
        while (i < code.length() &&
               (code.charAt(i) == ' ' || code.charAt(i) == '\t' || code.charAt(i) == '\r')) {
            i++;
        }
    }
    public boolean est_caractere(char c) {
        return ((c >= 'a') && (c <= 'z')) || ((c >= 'A') && (c <= 'Z')) || c == '_';
    }
    public boolean est_chiffre(char n) {
        return (n >= '0' && n <= '9');
    }
    public String avancer() {
        String mot1 = "";
        while (i < code.length() &&
              (est_caractere(code.charAt(i)) || est_chiffre(code.charAt(i)))) {
            mot1 = mot1 + code.charAt(i);
            i++;
        }
        return mot1;
    }
    public String avanceroperateur() {
        String op = "";
        if (i < code.length() && code.charAt(i) == '=') {
            op = "=";
            i++;
        }
        return op;
    }
    public int verifier_tab() {
        int cpt = 0;
        while (i < code.length() && (code.charAt(i) == ' ' || code.charAt(i) == '\t')) {

            if (code.charAt(i) == ' ') {
                int k = 1;

                for (int position = 1; position < 4; position++) {
                    if (i + position >= code.length())
                        break;
                    if (code.charAt(i + position) == ' ')
                        k++;
                    else
                        break;
                }
                if (k == 4) {
                    i = i + 4;
                    cpt++;
                } else {
                    
                    i++;
                }
            }
            else if (code.charAt(i) == '\t') {
                cpt++;
                i++;
            }
        }
        return cpt;
    }
    public List<TOKEN> Analyser() {
        List<TOKEN> tokens = new ArrayList<>();
        while (i < code.length()) {
            System.out.println("Position i = " + i +" | char = " + code.charAt(i));
            sauterBlanc();
            if (code.charAt(i) == '#') {
    // Ignorer toute la ligne jusqu'au \n
    while (i < code.length() && code.charAt(i) != '\n') {
        i++;
    }
    continue; // retourner au début du while pour traiter le \n
}
            if (i >= code.length()) break;
            // --- Gestion des commentaires Python (# ...) ---

            mot = "";
            if (est_caractere(code.charAt(i))) {
                mot = mot + code.charAt(i);
                i++;
                mot = mot + avancer();

                switch (mot) {
                    case "MEHENNI": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.NOM)); break;
                    case "SONIA": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.PRENOM)); break;
                    case "if": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.IF)); break;
                    case "elif": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.ELIF)); break;
                    case "else": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.ELSE)); break;
                    case "while": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.WHILE)); break;
                    case "for": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.FOR)); break;
                    case "def": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.DEF)); break;
                    case "class": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.CLASSE)); break;
                    case "print": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.PRINT)); break;
                    case "and": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.AND)); break;
                    case "or": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.OR)); break;
                    case "not": tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.NOT)); break;
                    default:
                        tokens.add(new TOKEN(mot, TOKEN.TYPETOKEN.IDENTIFIER));
                }
            }
            else if (code.charAt(i) == '!') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("!=", TOKEN.TYPETOKEN.NEQ));
                    i++;
                } else {
                    System.out.println("Erreur : ! ne peut pas être seul en Python");
                    i++; 
                }
            }
            else if (code.charAt(i) == '=') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("==", TOKEN.TYPETOKEN.EQEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("=", TOKEN.TYPETOKEN.EQUALS));
                }
            }
            else if (code.charAt(i) == '+') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("+=", TOKEN.TYPETOKEN.PLUSEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("+", TOKEN.TYPETOKEN.PLUS));
                }
            }

            else if (code.charAt(i) == '-') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("-=", TOKEN.TYPETOKEN.MINUSEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("-", TOKEN.TYPETOKEN.MINUS));
                }
            }
            else if (code.charAt(i) == '*') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("*=", TOKEN.TYPETOKEN.MULTEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("*", TOKEN.TYPETOKEN.MULT));
                }
            }
            else if (code.charAt(i) == '/') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("/=", TOKEN.TYPETOKEN.DIVEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("/", TOKEN.TYPETOKEN.DIV));
                }
            }

            else if (code.charAt(i) == '%') {
                i++;
                if (i < code.length() && code.charAt(i) == '=') {
                    tokens.add(new TOKEN("%=", TOKEN.TYPETOKEN.MODEQ));
                    i++;
                } else {
                    tokens.add(new TOKEN("%", TOKEN.TYPETOKEN.MOD));
                }
            }
            else if (code.charAt(i) == '<') {
    i++;
    if (i < code.length() && code.charAt(i) == '=') {
        tokens.add(new TOKEN("<=", TOKEN.TYPETOKEN.LTE));
        i++;
    } else {
        tokens.add(new TOKEN("<", TOKEN.TYPETOKEN.LT));
    }
}
else if (code.charAt(i) == '>') {
    i++;
    if (i < code.length() && code.charAt(i) == '=') {
        tokens.add(new TOKEN(">=", TOKEN.TYPETOKEN.GTE));
        i++;
    } else {
        tokens.add(new TOKEN(">", TOKEN.TYPETOKEN.GT));
    }
}
            else if (code.charAt(i) == '(') { tokens.add(new TOKEN("(", TOKEN.TYPETOKEN.LPAREN)); i++; }
            else if (code.charAt(i) == ')') { tokens.add(new TOKEN(")", TOKEN.TYPETOKEN.RPAREN)); i++; }
            else if (code.charAt(i) == '?') { tokens.add(new TOKEN("?", TOKEN.TYPETOKEN.QMARK)); i++; }
            else if (code.charAt(i) == ':') { tokens.add(new TOKEN(":", TOKEN.TYPETOKEN.COLON)); i++; }
            else if (code.charAt(i) == ',') { tokens.add(new TOKEN(",", TOKEN.TYPETOKEN.COMMA)); i++; }
            

            else if (code.charAt(i) == '"' || code.charAt(i) == '\'') {
                char delim = code.charAt(i);
                i++;

                String contenu = "";

                while (i < code.length() && code.charAt(i) != delim) {
                    contenu = contenu + code.charAt(i);
                    i++;
                }

                if (i < code.length()) {
                    i++;
                    tokens.add(new TOKEN(contenu, TOKEN.TYPETOKEN.CHAINE));
                } else {
                    System.out.println("Erreur : chaîne non fermée.");
                    
                }
            }

            else if (code.charAt(i) == '\n') {
                tokens.add(new TOKEN("\\n", TOKEN.TYPETOKEN.NEWLINE));
                i++;

                int ancienneEsp = esp;
                compteur = verifier_tab();
                
                if(compteur == 0 && ancienneEsp == 0){
                    esp = 0;
                }
                else {
                if (compteur > ancienneEsp)
                    tokens.add(new TOKEN("INDENT", TOKEN.TYPETOKEN.INDENT));
                else if (compteur < esp)
                    tokens.add(new TOKEN("DEDENT", TOKEN.TYPETOKEN.DEDENT));

                esp = compteur;
            }
            }

            else if (est_chiffre(code.charAt(i))) {
                String nb = "";
                while (i < code.length() && est_chiffre(code.charAt(i))) {
                    nb = nb + code.charAt(i);
                    i++;
                }
                tokens.add(new TOKEN(nb, TOKEN.TYPETOKEN.NUMBER));
            }

            else {
                tokens.add(new TOKEN("" + code.charAt(i), TOKEN.TYPETOKEN.ERROR));
    System.out.println("Erreur lexicale : caractère invalide '" + code.charAt(i) + "'");
                i++;
            }
        }
        while (!tokens.isEmpty() && tokens.get(tokens.size() - 1).getTYPETOKEN() == TOKEN.TYPETOKEN.NEWLINE) {
    tokens.remove(tokens.size() - 1);
}
      tokens.add(new TOKEN("EOF", TOKEN.TYPETOKEN.EOF));
      
        return tokens;
    }

    
}

