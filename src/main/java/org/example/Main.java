package org.example;

public class Main {
    public static void main(String[] args) {
        Dragon dragon_1 = new Dragon("Смауг", 1000);
        Dragon dragon_2 = new Dragon("Twister", 900);

        dragon_1.fire(dragon_2);
    }
}