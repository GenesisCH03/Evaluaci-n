package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

    public void Ejercicio2() {
        int num=0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero del mes:");
        num = sc.nextInt();

        if(num<0 && num>12){
            System.out.println("ERROR - NUMERO EXCEDIDO."+num);
        } else if(num >= 1 && num < 4){
            System.out.println("PRIMER TRIMESTRE :1-3: "+num);
        } else if(num > 3 || num < 7){
            System.out.println("SEGUNDO TRIMESTRE :4-6: "+num);
        } else if(num > 6 || num < 10){
            System.out.println("TERCER TRIMESTRE :7-9: "+num);
        } else if(num > 10 || num < 12){
            System.out.println("CUARTO TRIMESTRE :10-12: "+num);
        }

    }
}
