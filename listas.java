package LISTAS;

import java.util.ArrayList;
import java.util.List;

public class listas {

    public static void main(String[] args) {

        List<String> lis_nombres = new ArrayList<>();

        // Agregar nombres iniciales
        lis_nombres.add("Walter");
        lis_nombres.add("Manuel");
        lis_nombres.add("Sonia");
        lis_nombres.add("Andre");
        lis_nombres.add("Pedro");

        // Mostrar lista inicial
        System.out.println("Lista inicial: " + lis_nombres);
        System.out.println("Tamaño inicial: " + lis_nombres.size());

        // Eliminar posición 1
        lis_nombres.remove(1);
        System.out.println("\nDespués de eliminar la posición 1:");
        System.out.println("Lista: " + lis_nombres);
        System.out.println("Tamaño: " + lis_nombres.size());

        // Agregar primer nombre nuevo
        lis_nombres.add("Pepito");
        System.out.println("\nDespués de agregar 'Pepito':");
        System.out.println("Lista: " + lis_nombres);
        System.out.println("Tamaño: " + lis_nombres.size());

        // Agregar segundo nombre nuevo
        lis_nombres.add("Carlos");
        System.out.println("\nDespués de agregar 'Carlos':");
        System.out.println("Lista: " + lis_nombres);
        System.out.println("Tamaño: " + lis_nombres.size());

        // Imprimir la lista elemento por elemento
        System.out.println("\nLista final elemento por elemento:");
        for (String nombre : lis_nombres) {
            System.out.println(nombre);
        }
    }
}
