package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Flyable sparrow = new Sparrow();
        Flyable eagle = new Eagle();
        Moveable ostrich = new Ostrich();
        Moveable penguin = new Penguin();

        List<Moveable> birds = new ArrayList<>();
        birds.add(sparrow);
        birds.add(eagle);
        birds.add(ostrich);
        birds.add(penguin);

        System.out.println(".... All Birds Moving ....");
        for (Moveable bird : birds) {
            bird.move();
        }

        List<Flyable> flyers = new ArrayList<>();
        flyers.add(sparrow);
        flyers.add(eagle);
        
        System.out.println("\n.... Flying Birds Only ....");
        for (Flyable flyer : flyers) {
            flyer.fly();
        }
    }
}