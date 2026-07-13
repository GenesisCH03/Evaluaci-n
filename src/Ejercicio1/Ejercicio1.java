package Ejercicio1;

public class Ejercicio1 {
       public void  ConvertirStringAInt(){
           String texto = "123";
           int numero = 0;

           try {
               numero = Integer.parseInt(texto);
               System.out.println("Conversión string a numero: " + numero);
           } catch (NumberFormatException e) {
               System.out.println("El String no es un número válido: " + e.getMessage());
           }

       }

}
