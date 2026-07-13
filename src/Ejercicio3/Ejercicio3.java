package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

    public void sumaPromedio(){
        int num;
        int suma=0;
        int promedio=0;

        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();

        for(int i=0; i<num; i++){
            suma = suma + i;
            promedio = suma / num;
        }
        System.out.println("SUMA: "+suma);
        System.out.println("PROMEDIO: "+promedio);
    }
}
