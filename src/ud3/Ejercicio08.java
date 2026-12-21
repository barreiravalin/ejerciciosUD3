package ud3;

import java.util.Scanner;

public class Ejercicio08 {

    private static int getNumeroDigitos(int n){
//        String cadena = String.valueOf(n);
//        return cadena.length();
        if (n == 0)
            return 1;
        
        int contador = 0;

        while (n != 0){
            contador++;
            n /= 10;
        }
        
        return contador;
    }
    
    private static int invertir(int n){
        int res = 0;
        
        while (n != 0){
            res = res * 10 + n % 10;
            n /= 10;
        }
        
        return res;
    }
    
    private static boolean todosDigitosImpares(int n){
        int unidades;
        
        while (n != 0){ 
            unidades = n % 10;
            if (unidades % 2 == 0)
                return false;
            n /= 10;
        }
        
        return true;
    }

    private static boolean esReversible(int n){
        int nInvertido = invertir(n);
        
        if (getNumeroDigitos(n) != getNumeroDigitos(nInvertido))
            return false;
        
        int suma = n + nInvertido;
        
        return todosDigitosImpares(suma);
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Cuántos números reversibles: ");
        int max = in.nextInt();
        int contador = 0;
        int n = 1;
        
        while (contador < max) {
            if (esReversible(n)) {
                contador++;
                if (contador == max)
                    System.out.println(n);
                else
                    System.out.print(n + ", ");
            }
            n++;
        }
    }
}