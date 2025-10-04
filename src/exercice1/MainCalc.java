package exercice1;

import java.util.Scanner;

/**
 * Programme de test pour la classe Calculator.
 * Illustre l'utilisation de try–catch–finally et une interaction utilisateur.
 */
public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);

        try {
            // Tests automatiques
            System.out.println("5 + 3 = " + calc.add(5, 3));
            System.out.println("7 - 2 = " + calc.sub(7, 2));
            System.out.println("4 * 6 = " + calc.mul(4, 6));
            System.out.println("10 / 2 = " + calc.div(10, 2));

            // Test avec division par zéro
            System.out.println("10 / 0 = " + calc.div(10, 0));

        } catch (CalculatorException ex) {
            System.err.println("Erreur de calcul : " + ex.getMessage());
        } finally {
            System.out.println("Fin des tests automatiques.\n");
        }

        // Interaction avec l'utilisateur
        try {
            System.out.print("Entrez le premier nombre : ");
            double a = sc.nextDouble();
            System.out.print("Entrez l'opérateur (+, -, *, /) : ");
            String op = sc.next();
            System.out.print("Entrez le deuxième nombre : ");
            double b = sc.nextDouble();

            double result;
            switch (op) {
                case "+": result = calc.add(a, b); break;
                case "-": result = calc.sub(a, b); break;
                case "*": result = calc.mul(a, b); break;
                case "/": result = calc.div(a, b); break;
                default: throw new CalculatorException("Opérateur inconnu : " + op);
            }

            System.out.println("Résultat : " + result);

        } catch (CalculatorException ex) {
            LoggerTP1.logError("Erreur de calcul : " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Entrée invalide : " + ex.getMessage());
        } finally {
            System.out.println("Fin du programme.");
            sc.close();
        }
    }
}