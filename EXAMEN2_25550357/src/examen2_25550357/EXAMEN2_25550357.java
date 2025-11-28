/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen2_25550357;

import java.util.Scanner;

/**
 *
 * @author aldop
 */
public class EXAMEN2_25550357 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int usu, opcion;
        Scanner sc = new Scanner(System.in);
        System.out.println("INGRESE UN NUMERO ENTERO");
        usu = sc.nextInt();
        System.out.println("PRESIONE 1 PARA LOS PRIMOS");
        System.out.println("PRESIONE 2 PARA LOS NO PRIMOS");
        opcion = sc.nextInt();
        if(opcion==1) {
            System.out.println("NUMEROS PRIMOS HASTA " + usu + ":");
            for (int i = 2; i <= usu; i++) {
                boolean esPrimo = true;
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }
                if (esPrimo) {
                    System.out.println(i + " **");
                }
            }
        }else if(opcion == 2){
            System.out.println("NUMEROS NO PRIMOS HASTA " + usu + ":");
            for (int i = 1; i <= usu; i++){
                boolean esPrimo = true;
                if (i <= 1) esPrimo = false;
                for (int j = 2; j < i; j++){
                    if (i % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }if (!esPrimo) {
                    System.out.println(i + " **");
                }
            }
        }else {
            System.out.println("OPCION INVALIDA");
        }
    }
}
    