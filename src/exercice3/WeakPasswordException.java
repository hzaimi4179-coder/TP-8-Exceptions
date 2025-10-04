package exercice3;

public class WeakPasswordException  extends InvalidUserException {
    private static final long serialVersionUID = 1L;

	public WeakPasswordException() {
        super("Mot de passe trop court (minimum 6 caractères)");
    }
}
