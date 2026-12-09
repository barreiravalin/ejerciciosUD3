package ud3;

import java.util.Scanner;

public class Ejercicio11 {

    private static boolean esPerfecto(int n){
        int suma = 1;
        
        for (int i = 2; i < n; i++) 
            if (n %  i == 0)
                suma += i;
        
        return suma == n;
    }
    
    public static void main(String[] args) {
        final int MAX = 5;
        Scanner in = new Scanner(System.in);
        int contador = 0;
        int n = 2;
        
        while (contador < MAX){
            if (esPerfecto(n)) {
                contador++;
                if (contador == MAX)
                    System.out.println(n);
                else
                    System.out.print(n + ", ");
            }
            n++;
        }
    }
}