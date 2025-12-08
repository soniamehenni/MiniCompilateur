/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lexical;

/**
 *
 * @author PERSO
 */
public class TOKEN {
    public String lexeme;
    public TYPETOKEN token;
    
    public TOKEN(String lexeme, TYPETOKEN token) {
        this.lexeme = lexeme;
        this.token = token;
    }
    public String getLexeme() {
        return lexeme;
    }
    public TYPETOKEN getTYPETOKEN() {
        return token;
    }
    
    public enum TYPETOKEN {
        //mots-clés
        IF,
        ELSE,
        ELIF,
        WHILE,
        FOR,
        IN,
        PASS,
        TRY,
        EXCEPT,
        BREAK,
        CONTINUE,
        CLASSE,
        DEF,
        PRINT,
        
        //identificateur
        IDENTIFIER,
        
        //types
        CHAINE,
        NOM,
        PRENOM,
        
        //afectation logique
        AND,
        OR,
        NOT,
        TRUE,
        FALSE,
        
        //affectation arithmitique
        EQUALS, // =
        PLUS, // +
        MINUS, // -
        MULT, // *
        DIV, // /
        MOD,  // %
        
        
        
        MULTEQ, // *=
        DIVEQ, // /=
        MODEQ, // %=
        
        //incrementation et decrementation
        PLUSEQ, //+=
        MINUSEQ, //-=
        
        //Operateurs de comparaison
        EQEQ, //==
        NEQ, //!=
        LT, // <
        GT, // >
        LTE, // <=
        GTE, // >=
        
        //nombre
        NUMBER,
        
        //Les symboles
        LPAREN, //(
        RPAREN, // )
        QMARK, //?
        COLON, // debut d'un bloc
        NEWLINE, //retour a la ligne
        INDENT, // le debut d'un bloc d'instruction
        DEDENT, // fin d'un bloc d'instructions
        COMMA,
        EOF, 
        ERROR,
    }
}
