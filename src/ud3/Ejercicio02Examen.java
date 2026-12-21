package ud3;

import java.util.Scanner;

public class Ejercicio02Examen {

    private static boolean tieneMinuscula(String password){
        for (int i = 0; i < password.length(); i++) 
            if (Character.isLowerCase(password.charAt(i)))
                return true;
        return false;
    }
    
    private static boolean tieneMayuscula(String password){
        for (int i = 0; i < password.length(); i++) 
            if (Character.isUpperCase(password.charAt(i)))
                return true;
        return false;
    }
    
    private static boolean tieneDigito(String password){
        for (int i = 0; i < password.length(); i++) 
            if (Character.isDigit(password.charAt(i)))
                return true;
        return false;
    }
    
    private static boolean tieneSimbolo(String password){
        String simbolos = "+_)(*&^%$#@!./,;{}";
        
        for (int i = 0; i < password.length(); i++) 
            if (simbolos.contains(String.valueOf(password.charAt(i))))
                return true;
        return false;
    }
    
    private static boolean esValida(String password){
        /* Es válida si:
            - contiene, al menos una letra minúscula
            - contiene, al menos una letra mayúscula
            - contiene, al menos un dígito
            - contiene, al menos, un símbolo de +_)(*&^%$#@!./,;{}
            - tiene, al menos, 12 caracteres
        */
        return  tieneMinuscula(password)    &&
                tieneMayuscula(password)    &&
                tieneDigito(password)       &&
                tieneSimbolo(password)      &&
                password.length() >= 12;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println(esValida(in.nextLine())? "OK" : "ERROR");
    }

}