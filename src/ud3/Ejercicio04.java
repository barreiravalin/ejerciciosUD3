package ud3;

import java.util.Scanner;

public class Ejercicio04 {

    private static boolean esLetra(char letra){
        letra = Character.toLowerCase(letra);
        return (letra >= 'a' && letra <= 'z');
    }
    
    private static boolean esConsonante(char letra){
        return Character.isLetter(letra) && !esVocal(letra);
    }
    
    private static boolean esVocal(char letra){
        letra = Character.toLowerCase(letra);
        return letra == 'a' || letra == 'e' || letra == 'i' || 
               letra == 'o' || letra == 'u';
    }            
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String texto;

        while ((texto = in.nextLine()).length() != 1)
            System.out.println("Debe introducir solo una letra.");
        
        if (esVocal(texto.charAt(0)))
            System.out.println("Es vocal");
        else if (esConsonante(texto.charAt(0)))
            System.out.println("Es consonante");
        else
            System.out.println("Es un símbolo o un número");
        
    }

}