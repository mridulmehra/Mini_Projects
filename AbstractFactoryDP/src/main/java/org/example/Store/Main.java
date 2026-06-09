package org.example.Store;

public class Main {
    public static void main(String[] args) {
        OSFactory mac = new Mac();
        Button macButton = mac.createButton();
        macButton.click();
    }
}
