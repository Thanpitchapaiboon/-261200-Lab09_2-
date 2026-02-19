package oop.lsp;

public class Sparrow implements Flyable{ // บินได้ก็ต้องเคลื่อนที่ได้ ดังนั้นจึงต้องมีทั้งโค้ดของ move และ fly
    @Override
    public void move() {
        System.out.println("Sparrow hops around on the ground.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow takes flight with quick wing beats!");
    }

}
