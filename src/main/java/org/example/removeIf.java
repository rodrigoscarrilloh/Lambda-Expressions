package org.example;

/* LAMBDAS Y ARREGLOS/LISTAS */
import java.util.function.*;
import java.util.*;

public class removeIf{

    public static void main(String[] args) {
        remover();

    }

    public static void remover(){
        List<String> lista = new ArrayList<>();
        lista.add("uno");
        lista.add("dos");
        lista.add("tres");
        lista.add("cuatro");
        lista.add("cinco");

        System.out.println( "\nLista: \n"+ lista );

        lista.removeIf( s->s.charAt(0) == 'c' );
        System.out.println("\nSin c: \t"+ lista );

        lista.removeIf(n -> n.length() > 3);
        System.out.println("\nPalabras con más de 3 letras: \t"+ lista );

        lista.removeIf(n -> n.length() < 5);
        System.out.println("\nPalabras con menos de 5 letras: \t"+ lista );

        lista.removeIf(n -> n.contains("S"));
        System.out.println("\nPalabras que contienen letra S: \t"+ lista );


        System.out.println("\nPalabras que NO contienen letra 'o': \t"+lista);
    }

    public static void ordenar(){
        List<String> lista = new ArrayList<>();
        lista.add("uno");
        lista.add("dos");
        lista.add("tres");
        lista.add("cuatro");
        lista.add("cinco");

        lista.sort( (s1, s2)-> s1.compareTo(s2) );
        System.out.println( "\nLista Ordenada: \n"+ lista );
        lista.sort((s2,s1) -> s1.compareTo(s2));
        System.out.println( "\nLista Orden invertido \n"+ lista );
    }

    public static void paraCadaUno(){
        List<String> lista = new ArrayList<>();
        lista.add("uno");
        lista.add("dos");
        lista.add("tres");
        lista.add("cuatro");
        lista.add("cinco");

        System.out.println( "\nPara cada palabra: Imprime ");
        lista.forEach( p -> System.out.println(p) );

        System.out.println( "\nPara cada palabra: Imprime en mayusculas ");

        System.out.println( "\nPara cada palabra: cambia las letra a por 4 y las o por 0 ");

        System.out.println( "\nPara cada palabra: Indica si su tamaño es mayor a 3 ");
    }
}
