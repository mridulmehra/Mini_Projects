package org.example;

public class Latte implements Coffee{
    @Override
    public int getCost() {
        return 10;
    }

    @Override
    public String getDis() {
        return "Latte";
    }
}
