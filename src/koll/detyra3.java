package koll;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class detyra3 {

    public static void main(String[] args) {
        CinemaApp.run();
    }
}

class Customer {

    private String id;
    private String emri;

    public Customer(String id, String emri) {
        this.id = id;
        this.emri = emri;
    }

    public String getId() {
        return id;
    }

    public String getEmri() {
        return emri;
    }
}

class Movie {

    private String titulli;
    private String orari;
    private double cmimi;

    public Movie(String titulli, String orari, double cmimi) {
        this.titulli = titulli;
        this.orari = orari;
        this.cmimi = cmimi;
    }

    public String getTitulli() {
        return titulli;
    }

    public String getOrari() {
        return orari;
    }

    public double getCmimi() {
        return cmimi;
    }
}

class Reservation {

    private Customer customer;
    private Movie movie;
    private int ulsja;
    private boolean aktive;

    public Reservation(Customer customer, Movie movie, int ulsja, boolean aktive) {
        this.customer = customer;
        this.movie = movie;
        this.ulsja = ulsja;
        this.aktive = aktive;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getUlsja() {
        return ulsja;
    }

    public boolean isAktive() {
        return aktive;
    }

    public void anuloRezervimin() {
        aktive = false;
    }
}

class Cinema {

    private ArrayList<Movie> movies = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();

    private HashSet<Reservation> reservations = new HashSet<>();

    private HashMap<String,ArrayList<Reservation>> historiku = new HashMap<>();

    public void shtoCustomer(Customer customer) {
        customers.add(customer);
    }

    public void shtoMovie(Movie movie) {
        movies.add(movie);
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public boolean ulsjaELire(Movie movie, int nrUlses) {
        for (Reservation r : reservations) {
            if (r.getMovie() == movie && r.getUlsja() == nrUlses && r.isAktive()) {
                return false;
            }
        }
        return true;
    }

    public void rezervo(Customer customer, Movie movie, int ulsja) {
        if (!ulsjaELire(movie, ulsja)) {
            System.out.println("Kjo ulëse është e rezervuar!");
            return;
        }
        Reservation r = new Reservation(customer, movie, ulsja, true);
        reservations.add(r);
        if (!historiku.containsKey(customer.getId())) {
            historiku.put(customer.getId(), new ArrayList<>());
        }
        historiku.get(customer.getId()).add(r);
        System.out.println("Rezervimi u krye me sukses.");
    }

    public void anuloRezervimin(Customer customer, Movie movie, int ulsja) {

        for (Reservation r : reservations) {
            if (r.getCustomer() == customer && r.getMovie() == movie && r.getUlsja() == ulsja && r.isAktive()) {
                r.anuloRezervimin();
                System.out.println("Rezervimi u anulua.");
                return;
            }
        }
        System.out.println("Rezervimi nuk ekziston.");
    }

    public void shfaqUleset(Movie movie) {
        System.out.println("Ulëset për filmin: " + movie.getTitulli());

        for (int i = 1; i <= 20; i++) {
            if (ulsjaELire(movie, i)) {
                System.out.println("Ulësja " + i + " - E lirë");
            } else {
                System.out.println("Ulësja " + i + " - E rezervuar");
            }
        }
    }

    public void shfaqHistorikun(Customer customer) {
        ArrayList<Reservation> lista = historiku.get(customer.getId());

        if (lista == null) {
            System.out.println("Nuk ka rezervime.");
            return;
        }

        System.out.println("Historiku i " + customer.getEmri());

        for (Reservation r : lista) {
            System.out.println(r.getMovie().getTitulli() + " | Ulësja " + r.getUlsja() + " | " + (r.isAktive() ? "Aktive" : "Anuluar"));
        }
    }
}

class CinemaApp {

    private static Cinema cinema =
            new Cinema();

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {

            displayMenu();

            int choice = scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    shtoCustomer(scanner);
                    break;

                case 2:
                    shtoMovie(scanner);
                    break;

                case 3:
                    rezervo(scanner);
                    break;

                case 4:
                    anuloRezervimin(scanner);
                    break;

                case 5:
                    shfaqHistorikun(scanner);
                    break;

                case 6:
                    shfaqUleset(scanner);
                    break;

                case 0:
                    running = false;
                    System.out.println("Programi u mbyll.");
                    break;

                default:
                    System.out.println("Zgjedhje e pavlefshme.");
            }
        }
    }

    private static void shtoCustomer(Scanner scanner) {

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Emri: ");
        String emri = scanner.nextLine();

        cinema.shtoCustomer(new Customer(id, emri));
    }

    private static void shtoMovie(Scanner scanner) {

        System.out.print("Titulli: ");
        String titulli = scanner.nextLine();

        System.out.print("Orari: ");
        String orari = scanner.nextLine();

        System.out.print("Cmimi: ");
        double cmimi = scanner.nextDouble();

        scanner.nextLine();

        cinema.shtoMovie(new Movie(titulli, orari, cmimi));
    }

    private static void rezervo(Scanner scanner) {

        System.out.print("ID e klientit: ");

        String id = scanner.nextLine();

        Customer customer = null;

        for (Customer c : cinema.getCustomers()) {
            if (c.getId().equals(id)) {
                customer = c;
                break;
            }
        }

        if (customer == null) {
            System.out.println("Klienti nuk ekziston.");

            return;
        }

        System.out.print("Titulli i filmit: ");

        String titulli = scanner.nextLine();

        Movie movie = null;

        for (Movie m : cinema.getMovies()) {

            if (m.getTitulli().equalsIgnoreCase(titulli)) {

                movie = m;
                break;
            }
        }

        if (movie == null) {

            System.out.println("Filmi nuk ekziston.");

            return;
        }

        System.out.print("Numri i ulëses: ");

        int ulsja = scanner.nextInt();

        scanner.nextLine();

        cinema.rezervo(customer, movie, ulsja);
    }

    private static void anuloRezervimin(Scanner scanner) {
        System.out.print("ID e klientit: ");

        String id = scanner.nextLine();
        Customer customer = null;
        for (Customer c : cinema.getCustomers()) {
            if (c.getId().equals(id)) {
                customer = c;
                break;
            }
        }
        if (customer == null) {
            System.out.println("Klienti nuk ekziston.");
            return;
        }
        System.out.print("Titulli i filmit: ");

        String titulli = scanner.nextLine();
        Movie movie = null;

        for (Movie m : cinema.getMovies()) {

            if (m.getTitulli().equalsIgnoreCase(titulli)) {

                movie = m;
                break;
            }
        }
        if (movie == null) {
            System.out.println("Filmi nuk ekziston.");
            return;
        }

        System.out.print("Numri i ulëses: ");

        int ulsja = scanner.nextInt();
        scanner.nextLine();
        cinema.anuloRezervimin(customer, movie, ulsja);
    }

    private static void shfaqHistorikun(Scanner scanner) {

        System.out.print("ID e klientit: ");

        String id = scanner.nextLine();
        Customer customer = null;
        for (Customer c : cinema.getCustomers()) {
            if (c.getId().equals(id)) {
                customer = c;
                break;
            }
        }

        if (customer == null) {
            System.out.println("Klienti nuk ekziston.");

            return;
        }

        cinema.shfaqHistorikun(customer);
    }

    private static void shfaqUleset(Scanner scanner) {
        System.out.print("Titulli i filmit: ");
        String titulli = scanner.nextLine();
        Movie movie = null;

        for (Movie m : cinema.getMovies()) {
            if (m.getTitulli().equalsIgnoreCase(titulli)) {
                movie = m;
                break;
            }
        }

        if (movie == null) {
            System.out.println("Filmi nuk ekziston.");
            return;
        }
        cinema.shfaqUleset(movie);
    }

    private static void displayMenu() {

        System.out.println("===== CINEMA APP =====");

        System.out.println("1. Shto Klient");

        System.out.println("2. Shto Film");

        System.out.println("3. Rezervo Ulëse");

        System.out.println("4. Anulo Rezervim");

        System.out.println("5. Shfaq Historikun");

        System.out.println("6. Shfaq Ulëset");

        System.out.println("0. Dil");

        System.out.print("Zgjedhja: ");
    }
}