package TransportasiOto;

class EBike extends Vehicle implements Rechargeable {
    private int batteryHealth;

    public EBike(String name, int speed, int energi, int batteryHealth) {
        super(name, speed, energi);
        this.batteryHealth = batteryHealth;
    }

    @Override
    void move() {
        if (energi <= 0) {
            System.out.println(name + " tidak bisa berjalan karena baterai habis");
            return;
        }

        System.out.println(name + " berjalan dengan bantuan listrik");

        energi -= 10;
        batteryHealth -= 5;

        // kehilangan kecepatan
        if (batteryHealth < 50) {
            speed -= 5;
            System.out.println(name + " kehilangan kecepatan karena baterai melemah");
        }

        if (energi < 15) {
            System.out.println(name + " hampir mati total karena energi rendah!");
        }
    }

    @Override
    public void recharge() {
        energi += 25;
        batteryHealth += 10;
        System.out.println(name + " berhasil di recharge");
    }
}