package kooll;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class detyra2 {

    public static void main(String[] args) {
        ParkingApp.run();
    }
}

class Vehicle {
    private String targa;
    private String tipi;

    public Vehicle(String targa, String tipi) {
        this.targa = targa;
        this.tipi = tipi;
    }

    public String getTarga() {
        return targa;
    }

    public String getTipi() {
        return tipi;
    }

    public double getTarifa() {
        return 2.0;
    }
}

class Car extends Vehicle {

    public Car(String targa) {
        super(targa, "Car");
    }

    @Override
    public double getTarifa() {
        return 3.0;
    }
}

class Motorcycle extends Vehicle {

    public Motorcycle(String targa) {
        super(targa, "Motorcycle");
    }

    @Override
    public double getTarifa() {
        return 1.5;
    }
}

class ParkingRecord {

    private Vehicle vehicle;
    private boolean aktiv;

    public ParkingRecord(Vehicle vehicle, boolean aktiv) {
        this.vehicle = vehicle;
        this.aktiv = aktiv;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isAktiv() {
        return aktiv;
    }

    public void regjistroDaljen() {
        aktiv = false;
    }
}

class Parking {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private HashSet<String> parkedVehicles = new HashSet<>();
    private HashMap<String, ArrayList<ParkingRecord>> historiku = new HashMap<>();
    private static final int MAX_SPACES = 20;

    public void shtoVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public void hyrje(Vehicle vehicle) {
        if (parkedVehicles.size() >= MAX_SPACES) {
            System.out.println("Parkingu eshte plot.");
            return;
        }
        if (parkedVehicles.contains(vehicle.getTarga())) {
            System.out.println("Automjeti eshte brenda.");
            return;
        }

        parkedVehicles.add(vehicle.getTarga());

        ParkingRecord record = new ParkingRecord(vehicle, true);

        if (!historiku.containsKey(vehicle.getTarga())) {
            historiku.put(vehicle.getTarga(), new ArrayList<>());
        }

        historiku.get(vehicle.getTarga()).add(record);

        System.out.println("Hyrja u regjistrua.");
    }

    public void dalje(String targa) {

        if (!parkedVehicles.contains(targa)) {

            System.out.println("Automjeti nuk eshte ne parking.");
            return;
        }

        parkedVehicles.remove(targa);

        ArrayList<ParkingRecord> lista = historiku.get(targa);

        if (lista != null) {
            for (ParkingRecord r : lista) {
                if (r.isAktiv()) {
                    r.regjistroDaljen();
                    break;
                }
            }
        }

        System.out.println("Dalja u regjistrua.");
    }

    public void shfaqAutomjetet() {

        System.out.println("Automjetet ne parking:");

        for (String targa : parkedVehicles) {

            System.out.println(targa);
        }
    }

    public void shfaqHistorikun(String targa) {

        ArrayList<ParkingRecord> lista = historiku.get(targa);

        if (lista == null) {
            System.out.println("Nuk ka historik.");
            return;
        }
        System.out.println("Historiku:");
        for (ParkingRecord r : lista) {
            System.out.println(r.getVehicle().getTarga() + " - " + r.getVehicle().getTipi() + " - " + (r.isAktiv() ? "Ne parking" : "Ka dale"));
        }
    }

    public void vendeTeLira() {
        System.out.println("Vende te lira: " + (MAX_SPACES - parkedVehicles.size()));
    }
}

class ParkingApp {

    private static Parking parking =
            new Parking();

    public static void run() {

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            displayMenu();

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    shtoVehicle(scanner);
                    break;

                case 2:
                    hyrje(scanner);
                    break;

                case 3:
                    dalje(scanner);
                    break;

                case 4:
                    parking.shfaqAutomjetet();
                    break;

                case 5:
                    historiku(scanner);
                    break;

                case 6:
                    parking.vendeTeLira();
                    break;

                case 0:
                    running = false;
                    System.out.println(
                            "Programi u mbyll.");
                    break;

                default:
                    System.out.println(
                            "Zgjedhje e pavlefshme.");
            }
        }
    }

    private static void shtoVehicle(
            Scanner scanner) {

        System.out.print(
                "Targa: ");
        String targa =
                scanner.nextLine();

        System.out.print(
                "Tipi (Car/Motorcycle): ");

        String tipi =
                scanner.nextLine();

        if (tipi.equalsIgnoreCase(
                "Car")) {

            parking.shtoVehicle(
                    new Car(targa));

        } else {

            parking.shtoVehicle(
                    new Motorcycle(
                            targa));
        }

        System.out.println(
                "Automjeti u shtua.");
    }

    private static void hyrje(
            Scanner scanner) {

        System.out.print(
                "Targa: ");

        String targa =
                scanner.nextLine();

        Vehicle vehicle = null;

        for (Vehicle v :
                parking.getVehicles()) {

            if (v.getTarga()
                    .equalsIgnoreCase(
                            targa)) {

                vehicle = v;
                break;
            }
        }

        if (vehicle == null) {

            System.out.println(
                    "Automjeti nuk ekziston.");
            return;
        }

        parking.hyrje(vehicle);
    }

    private static void dalje(
            Scanner scanner) {

        System.out.print(
                "Targa: ");

        String targa =
                scanner.nextLine();

        parking.dalje(targa);
    }

    private static void historiku(
            Scanner scanner) {

        System.out.print(
                "Targa: ");

        String targa =
                scanner.nextLine();

        parking.shfaqHistorikun(
                targa);
    }

    private static void displayMenu() {

        System.out.println(
                "\n===== PARKING APP =====");

        System.out.println(
                "1. Shto Automjet");

        System.out.println(
                "2. Regjistro Hyrje");

        System.out.println(
                "3. Regjistro Dalje");

        System.out.println(
                "4. Shfaq Automjetet");

        System.out.println(
                "5. Shfaq Historikun");

        System.out.println(
                "6. Shfaq Vendet e Lira");

        System.out.println(
                "0. Dil");

        System.out.print(
                "Zgjedhja: ");
    }
}