package org.example;

public class App {

    public static void main(String[] args) {

        DishStack stack = new DishStack();

        Dish oneDish = new Dish("A dish with one fish pattern on it");
        Dish twoDish = new Dish("A dish with two fish patterns on it");
        Dish redDish = new Dish("A dish with a red fish pattern on it");
        Dish blueDish = new Dish("A dish with a blue fish pattern on it");

        System.out.println(stack.size());

        stack.push(oneDish);
        stack.push(twoDish);
        stack.push(redDish);
        stack.push(blueDish);

        System.out.println(stack.size());

        System.out.println(stack.peek().description);

        System.out.println(stack.pop().description);
        System.out.println(stack.pop().description);

        System.out.println(stack.size());
    }
}