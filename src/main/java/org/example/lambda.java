package org.example;
import java.util.*;

public class lambda{

    public static void main(String[] args){
        //lambdaString();
        //lambda2();
        lambda3();
        //lambda4();
    }//main

    public static void lambdaString(){
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Hola");
        arr.add("Mundo");
        arr.add("Lambda");
        arr.add("Paradigmas");

        System.out.println("\nArreglo original: \n" +arr);

        arr.replaceAll( s->s.toUpperCase() );
        //arr.replaceAll( s->s.toLowerCase() );
        //arr.replaceAll( s->s.concat("ICO") );
        //arr.replaceAll( s->s.repeat(3));


        System.out.println("\nMayusculas: \n" +arr);
    }

    public static void lambda2(){
        var arr2 = new ArrayList<Integer>();
        for( int i=0; i<40; i++)
            arr2.add( (new Random()).nextInt(10) );

        System.out.println("\nEnteros: \n" +arr2);

        //arr2.replaceAll( n-> (int)Math.pow(n,2) );
        //arr2.replaceAll( n -> (n%2==0)?0:1 );
        //arr2.replaceAll( n -> n%2 );
        arr2.replaceAll( n -> { if(n%2==0)
            return 0;
        else
            return 1; });
        System.out.println("\nEnteros Cuadrado: \n" +arr2);
    }

    public static void lambda3(){
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Hola");
        arr.add("Mundo");
        arr.add("Lambda");
        arr.add("Paradigmas");

        System.out.println("\nArreglo original: \n" +arr);

        arr.removeIf( s->s.equals("Mundo") );
        System.out.println("\nSin mundo: \n" +arr);

        arr.removeIf( s->s.length() < 5 );
        System.out.println("\n: \n" +arr);

        //arr.removeIf( s -> (s.contains("l") || s.contains("L")) );
        //System.out.println("\nL: \n" +arr);

        arr.removeIf( s -> s.toLowerCase().contains("l") );
        System.out.println("\nL: \n" +arr);
    }

    public static void lambda4(){
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Hola");        arr.add("aguacate");
        arr.add("Mundo");       arr.add("estudiante");
        arr.add("Lambda");
        arr.add("Paradigmas");

        System.out.println("\nArreglo original: \n" +arr);

        arr.removeIf( s -> { String a[] = s.split("a");
            return (a.length>2);
        } );
        System.out.println("\nPalabras a: \n" +arr);
    }
}//class
