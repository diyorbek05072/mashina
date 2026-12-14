
public class Car {

    // Avtomobil xususiyatlari
    private String brand;
    private String model;
    private int year;
    private int speed;
    private int maxSpeed;

    // 1-konstruktor: parametrsiz konstruktor
    public Car() {
        this("Chevrolet", "Malibu 2", 2024, 240);
    }

    // 2-konstruktor: marka va model orqali
    public Car(String brand, String model) {
        this(brand, model, 2025, 220);
    }

    // 3-konstruktor: barcha parametrlar orqali
    public Car(String brand, String model, int year, int maxSpeed) {
        this.brand = brand;
        this.model = model;
        this.year = year;

        // Maksimal tezlik kamida 60 bo'lishi kerak
        this.maxSpeed = Math.max(60, maxSpeed);

        // Boshlang'ich tezlik 0
        this.speed = 0;
    }

    // Tezlikni oshirish metodi
    public void accelerate(int amount) {
        if (amount > 0) {
            speed = Math.min(maxSpeed, speed + amount);
        }
    }

    // Tezlikni kamaytirish metodi
    public void brake(int amount) {
        if (amount > 0) {
            speed = Math.max(0, speed - amount);
        }
    }

    // Avtomobilni to'xtatish metodi
    public void stop() {
        speed = 0;
    }

    // Getter metodlar
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getSpeed() {
        return speed;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    // Maksimal tezlikni o'zgartirish
    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = Math.max(60, maxSpeed);

        if (speed > this.maxSpeed) {
            speed = this.maxSpeed;
        }
    }
}
