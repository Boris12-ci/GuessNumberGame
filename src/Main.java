//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Génération d'un nombre aléatoire entre 1 et 100
        Random random = new Random();
        int numberToGuess = random.nextInt(100) + 1;

        // Scanner pour lire l'entrée de l'utilisateur
        Scanner scanner = new Scanner(System.in);

        int attempts = 0;
        int maxAttempts = 10;
        int userGuess;

        System.out.println("Jeu de Devinettes ");
        System.out.println("Devinez un nombre entre 1 et 100.");
        System.out.println("Vous avez 10 essais.");

        // Boucle de jeu
        while (attempts < maxAttempts) {

            System.out.print("Entrer un nombre : ");
            userGuess = scanner.nextInt();
            attempts++;

            // Comparaison du nombre entré avec le nombre aléatoire
            if (userGuess > numberToGuess) {
                System.out.println("Le nombre est plus petit.");
            } else if (userGuess < numberToGuess) {
                System.out.println("Le nombre est plus grand.");
            } else {
                System.out.println("Bravo ! Vous avez gagné en " + attempts + " essais.");
                break;
            }

            // Si les 10 essais sont atteints
            if (attempts == maxAttempts) {
                System.out.println("Vous avez perdu !");
                System.out.println("Le nombre était : " + numberToGuess);
            }
        }

        scanner.close();
    }
}