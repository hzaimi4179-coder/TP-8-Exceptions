package exercice3;

public class UnderageException extends InvalidUserException {
    private static final long serialVersionUID = 1L;

	public UnderageException(int age) {
        super("Utilisateur mineur (âge=" + age + ")");
    }
}