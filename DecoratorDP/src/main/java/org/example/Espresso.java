package org.example;

public class Espresso implements Coffee{

    @Override
    public int getCost() {
        return 8;
    }

    @Override
    public String getDis() {
        return "Espresso";
    }
}
