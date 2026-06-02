//AHMAD FALAKHIS SALAM YANG NYONTEK BAU KETEK
package TransportasiOto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String namaLengkap = "Ahmad Falakhis Salam";
        int duaDigitNPM = 59;

        int jumlahHuruf = namaLengkap.replace(" ", "").length();

        int jumlahVokal = 0;
        for (char c : namaLengkap.toLowerCase().toCharArray()) {
            if (c == 'a' || c == 'i' || c == 'u' || c == 'e' || c == 'o') {
                jumlahVokal++;
            }
        }

        int speedAwal = (duaDigitNPM * jumlahHuruf) % 120;
        int energiAwal = (jumlahHuruf * 7) + 20;

        System.out.println("=== DATA USER ===");
        System.out.println("Nama                 : " + namaLengkap);
        System.out.println("2 Digit NPM Terakhir : " + duaDigitNPM);
        System.out.println("Jumlah Huruf         : " + jumlahHuruf);
        System.out.println("Jumlah Vokal         : " + jumlahVokal);
        System.out.println("Speed Awal           : " + speedAwal);
        System.out.println("Energi Awal          : " + energiAwal);

        ArrayList<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("Mobil LEMBERGEMBER", speedAwal, energiAwal, 50));
        vehicles.add(new Drone("Drone ISRAELB2", speedAwal + 10, energiAwal, 100));
        vehicles.add(new EBike("Ebike ESEMKA", speedAwal - 10, energiAwal, 100));

        try {
            for (int round = 1; round <= jumlahVokal; round++) {
                System.out.println("\n=== RONDE " + round + " ===");

                for (Vehicle v : vehicles) {
                    v.move();
                    v.displayInfo();
                    System.out.println();

                    if (v instanceof Rechargeable && v.getenergi() < 20) {
                        Rechargeable r = (Rechargeable) v;
                        r.recharge();
                    }
                }
            }

            if (vehicles.size() > 10) {
                vehicles.get(10);
            } else {
                System.out.println("Data kendaraan tidak mencapai index 10");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error energi: " + e.getMessage());
        }
    }
}