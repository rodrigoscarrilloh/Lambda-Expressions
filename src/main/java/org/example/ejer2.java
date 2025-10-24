package org.example;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ejer2 {
    public static void main(String[] args) {
        functionLambda();
    }

    public static void functionLambda() {
        Supplier<Integer> quin = () -> 5*5;
        System.out.println(quin.get());
        BiFunction<Integer, Integer, Integer> doble = (x, y) -> 2*(x+y);
        System.out.println(doble.apply(5, 6));
        Function<Integer, Integer> impar = (x) -> (2*x)-1;
        System.out.println(impar.apply(5));
        UnaryOperator<String> replac = (String pal) -> pal.replaceAll("[O,o]","0");
        System.out.println(replac.apply("Neque porro quisquam est qui dolorem ipsum quia dolor sit amet, consectetur"));
    }
}
