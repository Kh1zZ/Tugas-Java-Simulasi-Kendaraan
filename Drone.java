package TransportasiOto;

class Drone extends Vehicle implements Rechargeable {
    private int altitude;
    private boolean isDestroyed = false;

    public Drone(String name, int speed, int energi, int altitude) {
        super(name, speed, energi);
        this.altitude = altitude;
    }

    @Override
    void move() {
        if (isDestroyed) {
            System.out.println(name + " sudah menjadi bangkai dan tidak bisa bergerak lagi.");
            return;
        }

        if (name.equalsIgnoreCase("Drone ISRAELB2")) {
            System.out.println("!!! PERINGATAN: " + name + " terdeteksi!");
            System.out.println(name + " TELAH DITEMBAK JATUH!");
            energi = 0;
            isDestroyed = true;
            return;
        }
        if (energi <= 0) {
            System.out.println(name + " tidak bisa terbang karena baterai habis!");
            return;
        }

        System.out.println(name + " terbang otomatis pada ketinggian " + altitude + " meter");

        energi -= 20;

        if (energi < 15) {
            System.out.println(name + " mengalami kerusakan sistem karena energi rendah!");
        }
    }

    @Override
    public void recharge() {
        if (isDestroyed) {
            System.out.println("Tidak bisa recharge " + name + ", drone sudah hancur!");
            return;
        }

        energi += 30;
        System.out.println(name + " sedang recharge. energi sekarang: " + energi);
    }
}