package org.example;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new Latte();
        System.out.println(coffee.getDis() + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDis() + coffee.getCost());
    }
}
