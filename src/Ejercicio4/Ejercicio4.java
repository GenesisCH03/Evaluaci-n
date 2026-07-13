package Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

    public void valorMaximoArreglo10(){
        int numeros[] = new int[10];
        int mayor=0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Numero 1: ");
        numeros[0]= sc.nextInt();
        System.out.println("Numero 2: ");
        numeros[1]= sc.nextInt();
        System.out.println("Numero 3: ");
        numeros[2]= sc.nextInt();
        System.out.println("Numero 4: ");
        numeros[3]= sc.nextInt();
        System.out.println("Numero 5: ");
        numeros[4]= sc.nextInt();
        System.out.println("Numero 6: ");
        numeros[5]= sc.nextInt();
        System.out.println("Numero 7: ");
        numeros[6]= sc.nextInt();
        System.out.println("Numero 8: ");
        numeros[7]= sc.nextInt();
        System.out.println("Numero 9: ");
        numeros[9]= sc.nextInt();
        System.out.println("Numero 10: ");
        numeros[10]= sc.nextInt();

        for(int i=0; i<10 ; i++){
            if(numeros[i]>mayor){
                mayor = numeros[i];
            }
        }
        System.out.println("Mayor acumulado: "+mayor);

    }
}
