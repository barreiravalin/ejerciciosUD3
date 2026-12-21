package ud3;

import java.util.Scanner;

public class Ejercicio05 {

    private static boolean esVocal(char letra){
        letra = Character.toLowerCase(letra);
        return letra == 'a' || letra == 'e' || letra == 'i' || 
               letra == 'o' || letra == 'u';
    }  
       
    private static int cuentaVocales(String texto){
        int contador = 0;
        
        for (int i = 0; i < texto.length(); i++) 
            if (esVocal(texto.charAt(i)))
                contador++;
        
        return contador;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Texto: ");
        String texto = in.nextLine();
        
        System.out.println(100D * cuentaVocales(texto) / texto.length());
    }

}