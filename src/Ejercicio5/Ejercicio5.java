package Ejercicio5;

public class Ejercicio5 {

    public void lenguajeLargo(){
        String[] lenguajes = {"Python", "JavaScript", "C", "TypeScript", "Go"};
        System.out.println("Nombres de lenguajes:");

        for (String nombre : lenguajes) {
            if (nombre.length() > 6) {
                System.out.println(nombre + " es un nombre largo.");
            } else {
                System.out.println(nombre + " no es un nombre largo.");
            }
        }
    }
}
