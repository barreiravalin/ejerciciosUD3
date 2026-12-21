package ud3;

public class Ejercicio32 {

    private static boolean gano(){
        int caras = 0;
        int cruces = 0;
        int pago = 0;
        
        do {
            pago++;
            if (Math.random() < 0.5)
                caras++;
            else 
                cruces++;
        } while (pago < 10 && caras < cruces + 3);
        
        return pago < 10;
    }
    
    public static void main(String[] args) {
        final int MAX = 1_000_000;
        int contador = 0;
        
        for (int i = 0; i < MAX; i++) 
            if (gano())
                contador++;
        
        System.out.println(contador);
    }
}