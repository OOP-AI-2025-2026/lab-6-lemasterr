package org.example;

public class Car implements Comparable {
    private int price;
    private int year;
    private int horsePower;

    public Car(int price, int year, int horsePower) {
        this.price = price;
        this.year = year;
        this.horsePower = horsePower;
    }

    public int getPrice() { return price; }
    public int getYear() { return year; }
    public int getHorsePower() { return horsePower; }
    public void setPrice(int price) { this.price = price; }
    public void setYear(int year) { this.year = year; }
    public void setHorsePower(int horsePower) { this.horsePower = horsePower; }

    @Override
    public int compareTo(Object o) {
        if (!(o instanceof Car)) return 0;
        Car c = (Car) o;

        if (this.price != c.price) return this.price < c.price ? 1 : -1;    // менша ціна → "більше"
        if (this.year != c.year)   return this.year > c.year ? 1 : -1;      // новіший → "більше"
        if (this.horsePower != c.horsePower) return this.horsePower > c.horsePower ? 1 : -1; // більше к.с. → "більше"
        return 0;
    }

    @Override
    public String toString() {
        return "Car{price=" + price + ", year=" + year + ", hp=" + horsePower + "}";
    }
}
