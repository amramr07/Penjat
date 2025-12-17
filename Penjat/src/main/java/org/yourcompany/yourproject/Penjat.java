/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

import java.util.Random;
import java.util.Scanner; 

/**
 *
 * @author alumne
 */
public class Penjat {

   public static void main(String[] args) {
        String[] PARAULES = {
            "hola", "cadira", "tisores", "riu", "fotografia", "escala",
            "llibre", "ordinador", "ratoli", "armari", "pati", "programa", "columna"
        };

       
        String paraulaSecreta = obtenirParaula(PARAULES);
        char[] estat = inicialitzarEstat(paraulaSecreta);
        int errors = 0;
        int maxErrors = 6;
        Scanner teclat = new Scanner(System.in);

        System.out.println("BENVINGUT AL JOC DEL PENJAT!");

        
        while (errors < maxErrors && !paraulaCompletada(estat)) {
            mostrarNinot(errors);
            mostrarEstat(estat);
            System.out.println("Errors: " + errors + "/" + maxErrors);

            char lletra = demanarLletra(teclat);

            
            if (actualitzarEstat(estat, paraulaSecreta, lletra)) {
                System.out.println("Molt bé! La lletra '" + lletra + "' hi és!");
            } else {
                System.out.println("Lletra incorrecta");
                errors++;
            }
        }

        
        mostrarNinot(errors);
        if (paraulaCompletada(estat)) {
            System.out.println("FELICITATS! Has endevinat la paraula: " + paraulaSecreta);
        } else {
            System.out.println("HAS PERDUT! La paraula era: " + paraulaSecreta);
        }
    }

    

    public static String obtenirParaula(String[] paraula) {
        Random random = new Random();
        int num = random.nextInt(1,14);
        return paraula[num];
    }

    public static void mostrarNinot(int errors) {
      String[] DIBUIXOS = {
    """
       +---+
           |
           |
           |
          ===
    """,
    """
       +---+
       O   |
           |
           |
          ===
    """,
    """
       +---+
       O   |
       |   |
           |
          ===
    """,
    """
       +---+
       O   |
      /|   |
           |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
           |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
      /    |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
      /|\\  |
          ===
    """
};
        System.out.println(DIBUIXOS[errors]);
    }

    public static char demanarLletra(Scanner teclat) {
        char lletra;
        do {
            System.out.print("Entra una lletra (a-z): ");
            String lletra2 = teclat.next();
            lletra = lletra2.charAt(0);
        } while (lletra < 'a' || lletra > 'z');
        return lletra;
    }

    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < estat.length; i++) {
            estat[i] = '_';
        }
        return estat;
    }

    public static void mostrarEstat(char[] estat) {
        System.out.print("PARAULA: ");
        for (char c : estat) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean encertat = false;
        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra) {
                estat[i] = lletra;
                encertat = true;
            }
        }
        return encertat;
    }

    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_') return false;
        }
        return true;
    }
}