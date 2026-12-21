package ud3;

import java.util.Scanner;

public class Ejercicio03 {

    private static boolean esTriangulo(int a, int b, int c){
        return a + b > c &&
               a + c > b &&
               b + c > a;
    }
    
    private static boolean esEquilatero(int a, int b, int c){
        return a == b && a == c;
    }
    
    private static boolean esEscaleno(int a, int b, int c){
        return a != b && a != c && b != c;
    }
    
    private static String getTipoTriangulo(int a, int b, int c){
        if (esTriangulo(a, b, c)){
            if (esEquilatero(a, b, c))
                return "Equilátero";
            else if (esEscaleno(a, b, c))
                return "Escaleno";
            else
                return "Isósceles";
        } else
            return "Los lados no forman un triángulo.";
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a, b, c;
        
        System.out.print("Longitud lado a: ");
        a = in.nextInt();
        System.out.print("Longitud lado b: ");
        b = in.nextInt();
        System.out.print("Longitud lado c: ");
        c = in.nextInt();
        
        System.out.println(getTipoTriangulo(a, b, c));
    }

}