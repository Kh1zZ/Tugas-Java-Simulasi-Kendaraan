package TransportasiOto;

abstract class Vehicle {
    protected String name;
    protected int speed;
    protected int energi;

    public Vehicle(String name, int speed, int energi) {
        this.name = name;
        this.speed = speed;
        this.energi = energi;
    }

    public int getenergi() {
        return energi;
    }

    public void setenergi(int energi) {
        if (energi < 0) {
            throw new IllegalArgumentException("energi tidak boleh minus!");
        }
        this.energi = energi;
    }

    abstract void move();

    public void displayInfo() {
        System.out.println("Nama Kendaraan : " + name);
        System.out.println("Kecepatan      : " + speed);
        System.out.println("Energi         : " + energi);
    }
}