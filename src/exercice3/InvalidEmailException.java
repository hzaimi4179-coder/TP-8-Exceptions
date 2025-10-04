package exercice3;

public class InvalidEmailException  extends InvalidUserException {
    private static final long serialVersionUID = 1L;

	public InvalidEmailException(String email) {
        super("Email invalide : " + email);
    }
}
