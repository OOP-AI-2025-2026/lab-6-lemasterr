package org.example;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog("Rex");
        Animal cat = new Cat("Murka");
        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());

        Point p = new Point(1, 2);
        p.moveTo(5, 7);
        System.out.println("Point: (" + p.getX() + ", " + p.getY() + ")");

        Smartphone phone = new Smartphone(50.45, 30.12);
        double[] c = phone.getCoordinates();
        System.out.println("GPS: [" + c[0] + ", " + c[1] + "]");
        phone.makeCall();
        phone.receiveCall();

        Car a = new Car(10000, 2020, 150);
        Car b = new Car(10000, 2018, 180);
        System.out.println("Car compare (a vs b): " + a.compareTo(b));
    }
}
