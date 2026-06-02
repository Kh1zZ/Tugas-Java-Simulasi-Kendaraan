package TransportasiOto;

class Car extends Vehicle {
    private int temperature;

    public Car(String name, int speed, int energi, int temperature) {
        super(name, speed, energi);
        this.temperature = temperature;
    }

    @Override
    void move() {
        if (energi <= 0) {
            System.out.println(name + " tidak bisa bergerak karena energi habis");
            return;
        }

        System.out.println(name + " melaju di jalan dengan kecepatan " + speed + " km/jam");

        energi -= 15;
        temperature += 20;

        if (temperature >= 100) {
            System.out.println(name + " mengalami OVERHEATING!");
            speed -= 10;
        }

        if (energi < 15) {
            System.out.println(name + " hampir rusak karena energi terlalu rendah!");
        }
    }
}