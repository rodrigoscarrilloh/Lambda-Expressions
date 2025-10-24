package org.example;

import java.util.function.Predicate;
import java.util.Scanner;


public class Predicados {

    public static void predicados() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digita una palabra: ");
        String palabra = sc.nextLine();
        Predicate<String> cincoMin = (x)->x.length()>=5;
        System.out.println(cincoMin.test(palabra));
        Predicate<String> cuatroMax = (x)->x.length()>4;
        System.out.println(cuatroMax.test(palabra));
        Predicate<String> cincoMax2 = (x)->( x.indexOf("a") != x.lastIndexOf("a"));

        System.out.println(palabra.indexOf("a"));
        System.out.println(palabra.lastIndexOf("a"));

        System.out.println(cincoMax2.test(palabra));
        Predicate<String> unionPal = cincoMin.and(cuatroMax);
        System.out.println(unionPal.test(palabra));
        System.out.println("Digita un numero: ");
        int number = sc.nextInt();
        Predicate<Integer> cincoMin2 = (x)->(x*2+43) > 50;
        System.out.println(cincoMin2.test(number));
        Predicate<Integer> negativeNum = (x)-> x<0;
        System.out.println(negativeNum.test(number));
        Predicate<Integer> unionNum = cincoMin2.and(negativeNum);
        System.out.println(unionNum.test(number));
    }

    public static void main(String[] args) {
        predicados();
    }

}
