package ud3;

import java.util.Scanner;

public class Abecedarias {

    private static boolean esAbecedaria(String palabra){
        for (int i = 0; i < palabra.length() - 1; i++) 
            if (palabra.charAt(i) > palabra.charAt(i + 1))
                return false;
        return true;
    }
    
    private static int getContadorAbecedarias(String frase){
        int contador = 0;
        Scanner in = new Scanner(frase);
        
        while (in.hasNext())
            if (esAbecedaria(in.next()))
                contador++;
        
        return contador;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String frase;
        
        while (!(frase = in.nextLine()).equals("ABCD"))
            System.out.println(getContadorAbecedarias(frase));
    }

}