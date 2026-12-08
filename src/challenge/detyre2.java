
package challenge;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class detyre2 {
    public static void main(String[] args) {
        LibraryApp.run();
    }
}

class User {
    private String Id;
    private String emri;

    public User(String id, String emri) {
        this.Id = id;
        this.emri = emri;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }
}

class Book {
    private String Author;
    private String BookTitle;

    public Book(String author, String bookTitle) {
        this.Author = author;
        this.BookTitle = bookTitle;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String author) {
        Author = author;
    }

    public String getBookTitle() {
        return BookTitle;
    }

    public void setBookTitle(String bookTitle) {
        BookTitle = bookTitle;
    }
}

class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    private HashSet<Huazimi> huazimet = new HashSet<>();

    private HashMap<String, ArrayList<Huazimi>> historiku = new HashMap<>();

    public void shtoUser(User user) {
        users.add(user);
    }

    public void shtoLiber(Book book) {
        books.add(book);
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public boolean eshteHuazuar(Book book) {
        for (Huazimi h : huazimet) {
            if (h.getBook() == book && h.isHuazuar()) {
                return true;
            }
        }
        return false;
    }

    public void huazoLiber(User user, Book book) {

        if (eshteHuazuar(book)) {
            System.out.println("Ky liber eshte i huazuar!");
        } else {

            Huazimi h = new Huazimi(user, book, true);

            huazimet.add(h);

            if (!historiku.containsKey(user.getId())) {
                historiku.put(user.getId(), new ArrayList<>());
            }

            historiku.get(user.getId()).add(h);

            System.out.println("Libri u huazua me sukses.");
        }
    }

    public void ktheLiber(User user, Book book) {

        for (Huazimi h : huazimet) {
            if (h.getUser() == user && h.getBook() == book && h.isHuazuar()) {
                h.ktheLibri();
                System.out.println("Libri u kthye.");
                return;
            }
        }

        System.out.println("Ky liber nuk eshte i huazuar nga ky user!");
    }

    public void shfaqHistorikun(User user) {

        ArrayList<Huazimi> lista = historiku.get(user.getId());

        if (lista == null) {
            System.out.println("Nuk ka huazime te bera.");
        } else {

            System.out.println("Historiku i " + user.getEmri() + ":");

            for (Huazimi h : lista) {

                System.out.println(h.getBook().getBookTitle() + "  " +(h.isHuazuar() ? "I huazuar" : "I kthyer"));
            }
        }
    }

    public void shfaqLibrat() {

        System.out.println("Librat e disponueshem:");

        for (Book b : books) {

            if (!eshteHuazuar(b)) {
                System.out.println(b.getBookTitle() + " " + b.getAuthor());
            }
        }

        System.out.println("Librat e huazuar:");

        for (Book b : books) {

            if (eshteHuazuar(b)) {
                System.out.println(b.getBookTitle() + " " + b.getAuthor());
            }
        }
    }
}

class Huazimi {

    private User user;
    private Book book;
    private boolean huazuar;

    public Huazimi(User user, Book book, boolean huazuar) {
        this.user = user;
        this.book = book;
        this.huazuar = huazuar;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public boolean isHuazuar() {
        return huazuar;
    }

    public void ktheLibri() {
        huazuar = false;
    }
}

class LibraryApp {

    private static Library library = new Library();

    public static void run() {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            displayMenu();

            int userInput = scanner.nextInt();
            scanner.nextLine();

            switch (userInput) {

                case 1:
                    shtoUser(scanner);
                    break;

                case 2:
                    shtoLiber(scanner);
                    break;

                case 3:
                    huazoLiber(scanner);
                    break;

                case 4:
                    ktheLiber(scanner);
                    break;

                case 5:
                    shfaqHistorikun(scanner);
                    break;

                case 6:
                    library.shfaqLibrat();
                    break;

                case 0:
                    running = false;
                    System.out.println("Programi u mbyll.");
                    break;

                default:
                    System.out.println("Zgjedhje e pavlefshme!");
            }
        }

        scanner.close();
    }

    private static void shtoUser(Scanner scanner) {

        System.out.print("Shkruaj ID: ");
        String id = scanner.nextLine();

        System.out.print("Shkruaj emrin: ");
        String emri = scanner.nextLine();

        library.shtoUser(new User(id, emri));
    }

    private static void shtoLiber(Scanner scanner) {

        System.out.print("Shkruaj autorin: ");
        String autori = scanner.nextLine();

        System.out.print("Shkruaj titullin: ");
        String titulli = scanner.nextLine();

        library.shtoLiber(new Book(autori, titulli));
    }

    private static void huazoLiber(Scanner scanner) {

        System.out.print("Shkruaj ID e userit: ");
        String id = scanner.nextLine();

        User user = null;

        for (User u : library.getUsers()) {

            if (u.getId().equals(id)) {
                user = u;
                break;
            }
        }

        if (user == null) {
            System.out.println("User nuk u gjet!");
            return;
        }

        System.out.print("Shkruaj titullin e librit: ");
        String titulli = scanner.nextLine();

        Book book = null;

        for (Book b : library.getBooks()) {

            if (b.getBookTitle().equalsIgnoreCase(titulli)) {
                book = b;
                break;
            }
        }

        if (book == null) {
            System.out.println("Libri nuk u gjet!");
            return;
        }

        library.huazoLiber(user, book);
    }

    private static void ktheLiber(Scanner scanner) {

        System.out.print("Shkruaj ID e userit: ");
        String id = scanner.nextLine();
        User user = null;
        for (User u : library.getUsers()) {
            if (u.getId().equals(id)) {
                user = u;
                break;
            }
        }
        if (user == null) {
            System.out.println("User nuk u gjet!");
            return;
        }

        System.out.print("Shkruaj titullin e librit: ");
        String titulli = scanner.nextLine();
        Book book = null;
        for (Book b : library.getBooks()) {
            if (b.getBookTitle().equalsIgnoreCase(titulli)) {
                book = b;
                break;
            }
        }
        if (book == null) {
            System.out.println("Libri nuk u gjet!");
            return;
        }
        library.ktheLiber(user, book);
    }

    private static void shfaqHistorikun(Scanner scanner) {

        System.out.print("Shkruaj ID e userit: ");
        String id = scanner.nextLine();

        User user = null;
        for (User u : library.getUsers()) {
            if (u.getId().equals(id)) {
                user = u;
                break;
            }
        }
        if (user == null) {
            System.out.println("User nuk u gjet!");
            return;
        }
        library.shfaqHistorikun(user);
    }

    private static void displayMenu() {
        System.out.println("===== LIBRARY APP =====");
        System.out.println("1. Shto User");
        System.out.println("2. Shto Liber");
        System.out.println("3. Huazo Liber");
        System.out.println("4. Kthe Liber");
        System.out.println("5. Shfaq Historikun");
        System.out.println("6. Shfaq Librat");
        System.out.println("0. Dil");
        System.out.print("Zgjedhja: ");
    }
}
