package exercice3;
import java.util.Scanner;


public class MainUser {
    public static void main(String[] args) {
        User[] users = {
            new User("Alice", 30, "alice@example.com", "secret123"),
            new User("", 25, "bob@example.com", "pass123"),
            new User("Bob", 16, "bob@example.com", "pass123"),
            new User("Charlie", 22, "invalid_email", "password"),
            new User("David", 28, "david@mail.com", "123")
        };

        for (User u : users) {
            try {
                u.validate();
                System.out.println("Utilisateur validé : " + u);
            } catch (InvalidUserException e) {
                LoggerTP3.logError("Validation échouée : " + e.getMessage());
            }
        }

        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("\n--- Création d'un utilisateur personnalisé ---");
            System.out.print("Nom : ");
            String nom = sc.nextLine();
            System.out.print("Âge : ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Email : ");
            String email = sc.nextLine();
            System.out.print("Mot de passe : ");
            String password = sc.nextLine();

            User custom = new User(nom, age, email, password);
            custom.validate();
            System.out.println("Utilisateur validé : " + custom);

        } catch (InvalidUserException e) {
            LoggerTP3.logError("Erreur : " + e.getMessage());
        } catch (Exception e) {
            LoggerTP3.logError("Entrée invalide : " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Fin du programme.");
        }
    }
}
