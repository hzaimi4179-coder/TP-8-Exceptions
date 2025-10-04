package exercice3;

public class User {
    private String nom;
    private int age;
    private String email;
    private String password;

    public User(String nom, int age, String email, String password) {
        this.nom = nom;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    
    public void validate() throws InvalidUserException {
                if (nom == null || nom.trim().isEmpty()) {
            throw new InvalidUserException("Nom d'utilisateur invalide");
        }
        if (age < 18) {
            throw new UnderageException(age);
        }
        
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
            throw new InvalidEmailException(email);
        }
        if (password == null || password.length() < 6) {
            throw new WeakPasswordException();
        }
    }

    @Override
    public String toString() {
        return String.format("User[nom=%s, age=%d, email=%s]", nom, age, email);
    }
}