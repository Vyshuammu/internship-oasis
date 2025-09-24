import java.util.*;

public class ExamSystem {

    // ================= User Class =================
    static class User {
        String userId;
        String password;
        String name;
        String email;

        User(String userId, String password, String name, String email) {
            this.userId = userId;
            this.password = password;
            this.name = name;
            this.email = email;
        }

        boolean authenticate(String enteredPassword) {
            return this.password.equals(enteredPassword);
        }

        void updateProfile(String newName, String newEmail) {
            this.name = newName;
            this.email = newEmail;
        }

        void updatePassword(String newPassword) {
            this.password = newPassword;
        }
    }

    // ================= Question Class =================
    static class Question {
        String question;
        String[] options;
        int correctAnswer;

        Question(String q, String[] opts, int ans) {
            this.question = q;
            this.options = opts;
            this.correctAnswer = ans;
        }
    }

    // ================= Exam Class =================
    static class Exam {
        List<Question> questions;
        Map<Integer, Integer> answers;
        int score;
        int duration; // seconds

        Exam(List<Question> questions, int duration) {
            this.questions = questions;
            this.duration = duration;
            this.answers = new HashMap<>();
            this.score = 0;
        }

        void startExam(Scanner sc) {
            long endTime = System.currentTimeMillis() + duration * 1000L;
            System.out.println("\n=== Exam Started === (You have " + duration + " seconds)");

            for (int i = 0; i < questions.size(); i++) {
                if (System.currentTimeMillis() > endTime) {
                    System.out.println("\n⏰ Time over! Auto-submitting...");
                    break;
                }

                Question q = questions.get(i);
                System.out.println("\nQ" + (i + 1) + ". " + q.question);
                for (int j = 0; j < q.options.length; j++) {
                    System.out.println((j + 1) + ") " + q.options[j]);
                }

                int choice = -1;
                while (true) {
                    System.out.print("Select option (1-" + q.options.length + "): ");
                    if (sc.hasNextInt()) {
                        choice = sc.nextInt();
                        if (choice >= 1 && choice <= q.options.length) {
                            break;
                        } else {
                            System.out.println("❌ Invalid choice. Try again.");
                        }
                    } else {
                        System.out.println("❌ Please enter a number.");
                        sc.next();
                    }
                }
                answers.put(i, choice - 1);
            }
            submit();
        }

        void submit() {
            int correct = 0;
            for (int i = 0; i < questions.size(); i++) {
                Integer ans = answers.get(i);
                if (ans != null && ans == questions.get(i).correctAnswer) {
                    correct++;
                }
            }
            score = correct;
            System.out.println("\n=== Exam Finished ===");
            System.out.println("Your Score: " + score + "/" + questions.size());
        }
    }

    // ================= Main System =================
    static Map<String, User> users = new HashMap<>();
    static User currentUser = null;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        seedUsers();

        boolean exit = false;
        while (!exit) {
            if (currentUser == null) {
                System.out.println("\n1. Login\n2. Exit");
                System.out.print("Choose: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        login(sc);
                        break;
                    case 2:
                        exit = true;
                        break;
                    default:
                        System.out.println("❌ Invalid choice.");
                        break;
                }
            } else {
                System.out.println("\nWelcome " + currentUser.name);
                System.out.println("1. Update Profile");
                System.out.println("2. Change Password");
                System.out.println("3. Start Exam");
                System.out.println("4. Logout");
                System.out.print("Choose: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        updateProfile(sc);
                        break;
                    case 2:
                        updatePassword(sc);
                        break;
                    case 3:
                        startExam(sc);
                        break;
                    case 4:
                        logout();
                        break;
                    default:
                        System.out.println("❌ Invalid choice.");
                        break;
                }
            }
        }

        sc.close();
        System.out.println("Session closed. Goodbye!");
    }

    static void seedUsers() {
        users.put("u1", new User("u1", "1234", "Alice", "alice@mail.com"));
        users.put("u2", new User("u2", "5678", "Bob", "bob@mail.com"));
    }

    static void login(Scanner sc) {
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        User u = users.get(id);
        if (u != null && u.authenticate(pass)) {
            currentUser = u;
            System.out.println("✅ Login Successful!");
        } else {
            System.out.println("❌ Invalid credentials.");
        }
    }

    static void logout() {
        currentUser = null;
        System.out.println("Logged out successfully.");
    }

    static void updateProfile(Scanner sc) {
        System.out.print("Enter new name: ");
        String newName = sc.nextLine();
        System.out.print("Enter new email: ");
        String newEmail = sc.nextLine();
        currentUser.updateProfile(newName, newEmail);
        System.out.println("Profile updated!");
    }

    static void updatePassword(Scanner sc) {
        System.out.print("Enter new password: ");
        String newPass = sc.nextLine();
        currentUser.updatePassword(newPass);
        System.out.println("Password updated!");
    }

    static void startExam(Scanner sc) {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is 2 + 2?", new String[]{"3", "4", "5"}, 1));
        questions.add(new Question("Which is the capital of India?", new String[]{"Delhi", "Mumbai", "Chennai"}, 0));
        questions.add(new Question("Who is known as father of Java?", new String[]{"James Gosling", "Guido van Rossum", "Bjarne Stroustrup"}, 0));

        Exam exam = new Exam(questions, 30);
        exam.startExam(sc);
    }
}
