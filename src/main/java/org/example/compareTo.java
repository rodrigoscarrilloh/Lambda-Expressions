package org.example;

import java.util.*;

public class compareTo {

    public static void main(String[] args) {



        List<String> nombres = new ArrayList<String>();
        nombres.add("Jose");
        nombres.add("Alberto");
        nombres.add("Elias");
        nombres.add("Rodrigo");
        nombres.add("Maria");
        nombres.add("Ana");
        nombres.add("Isabel");

        System.out.println("\nNombres: \n"+nombres);

        nombres.sort( (b1, b2) -> b1.compareTo(b2));
        System.out.println("\nNombres de A-Z: \n"+nombres);

        nombres.sort( (b2, b1) -> b1.compareTo(b2));
        System.out.println("\nNombres de Z-A: \n"+nombres);

        System.out.println("\nNombres - ForEach: \n");
        nombres.forEach(n -> System.out.println(n+", "));

        System.out.println("\nNombres Primera y ultima letra: \n");
        nombres.forEach(n -> System.out.print(n.charAt(0)+""+n.charAt(n.length()-1)+", "));

        System.out.println("\nNombres - numeroLetras: \n");
        nombres.forEach(n -> System.out.print("El nombre "+n+" tiene " + n.length() + " letras\n"));

        Map<String,Integer> nombres2 = new HashMap<String, Integer>();
        nombres2.put("Maria",5);
        nombres2.put("Jose",1);
        nombres2.put("Rodrigo",4);
        nombres2.put("Alberto",2);
        nombres2.put("Elias",3);
        nombres2.put("Isabel",7);
        nombres2.put("Ana",6);

        System.out.println("Claves");
        nombres2.keySet().forEach(n -> System.out.println(n));
        System.out.println("Valor");
        nombres2.values().forEach(n -> System.out.println(n));
    }
}
