import java.util.*;

public class LibrarySystem {

    // ================= Book Class =================
    static class Book {
        int id;
        String title;
        String author;
        boolean isIssued;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }
    }

    // ================= User Class =================
    static class User {
        String username;
        String password;
        boolean isAdmin;

        User(String username, String password, boolean isAdmin) {
            this.username = username;
            this.password = password;
            this.isAdmin = isAdmin;
        }
    }

    static List<Book> books = new ArrayList<>();
    static List<User> users = new ArrayList<>();
    static User currentUser = null;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();

        while (true) {
            if (currentUser == null) {
                loginMenu();
            } else if (currentUser.isAdmin) {
                adminMenu();
            } else {
                userMenu();
            }
        }
    }

    // ================= Seed Initial Data =================
    static void seedData() {
        books.add(new Book(1, "Java Programming", "James Gosling"));
        books.add(new Book(2, "Python Basics", "Guido van Rossum"));
        books.add(new Book(3, "C++ Primer", "Bjarne Stroustrup"));

        users.add(new User("admin", "admin123", true));
        users.add(new User("user1", "user123", false));
    }

    // ================= Login Menu =================
    static void loginMenu() {
        System.out.println("\n=== Library System Login ===");
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.username.equals(username) && u.password.equals(password)) {
                currentUser = u;
                System.out.println("✅ Login Successful!");
                return;
            }
        }
        System.out.println("❌ Invalid credentials. Try again.");
    }

    // ================= Admin Menu =================
    static void adminMenu() {
        System.out.println("\n=== Admin Menu ===");
        System.out.println("1. View All Books");
        System.out.println("2. Add Book");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Logout");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        sc.nextLine(); // clear buffer

        switch (choice) {
            case 1: viewBooks(); break;
            case 2: addBook(); break;
            case 3: updateBook(); break;
            case 4: deleteBook(); break;
            case 5: logout(); break;
            default: System.out.println("❌ Invalid choice."); break;
        }
    }

    // ================= User Menu =================
    static void userMenu() {
        System.out.println("\n=== User Menu ===");
        System.out.println("1. View Books");
        System.out.println("2. Search Book");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Logout");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1: viewBooks(); break;
            case 2: searchBook(); break;
            case 3: issueBook(); break;
            case 4: returnBook(); break;
            case 5: logout(); break;
            default: System.out.println("❌ Invalid choice."); break;
        }
    }

    // ================= Book Functionalities =================
    static void viewBooks() {
        System.out.println("\n--- All Books ---");
        for (Book b : books) {
            System.out.println("ID: " + b.id + ", Title: " + b.title + ", Author: " + b.author + ", Issued: " + b.isIssued);
        }
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    static void updateBook() {
        System.out.print("Enter Book ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {
            if (b.id == id) {
                System.out.print("Enter new Title: ");
                b.title = sc.nextLine();
                System.out.print("Enter new Author: ");
                b.author = sc.nextLine();
                System.out.println("✅ Book updated!");
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    static void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        books.removeIf(b -> b.id == id);
        System.out.println("✅ Book deleted if it existed.");
    }

    static void searchBook() {
        System.out.print("Enter keyword to search (title/author): ");
        String keyword = sc.nextLine().toLowerCase();

        System.out.println("\n--- Search Results ---");
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword) || b.author.toLowerCase().contains(keyword)) {
                System.out.println("ID: " + b.id + ", Title: " + b.title + ", Author: " + b.author + ", Issued: " + b.isIssued);
            }
        }
    }

    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("✅ Book issued successfully!");
                } else {
                    System.out.println("❌ Book is already issued.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("✅ Book returned successfully!");
                } else {
                    System.out.println("❌ Book was not issued.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    static void logout() {
        currentUser = null;
        System.out.println("✅ Logged out successfully.");
    }
}
