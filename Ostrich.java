package oop.lsp;

public class Ostrich implements Moveable{ // มันมีปีกแต่ไม่สามารถบินได้ ได้แค่เคลื่อนที่ จึงเขียนโค้ดเพียง move
    @Override
    public void move() {
        System.out.println("Ostrich runs fast across the savanna.");
    }
}
