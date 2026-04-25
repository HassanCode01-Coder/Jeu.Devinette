import java.util.Random;
import java.util.Scanner;

// Classe qui gère toute la logique du jeu
public class Game {

    // Attributs privés pour stocker les informations du jeu
    private int randomNumber; // nombre à deviner
    private int maxAttempts = 10; // nombre maximum d'essais
    private int attempts = 0; // nombre d'essais effectués

    // Constructeur : initialise le nombre aléatoire
    public Game() {
        Random random = new Random();
        this.randomNumber = random.nextInt(100) + 1; // génère un nombre entre 1 et 100
    }

    // Méthode principale qui lance le jeu
    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean found = false; // permet de savoir si le joueur a trouvé

        System.out.println("🎮 Jeu de devinettes !");
        System.out.println("Devine un nombre entre 1 et 100. Tu as 10 essais.");

        // Boucle qui continue tant que le joueur n'a pas trouvé et qu'il reste des essais
        while (attempts < maxAttempts && !found) {

            System.out.print("Essai " + (attempts + 1) + " : ");
            int guess = scanner.nextInt(); // lecture du nombre saisi
            attempts++; // on augmente le compteur d'essais

            // Comparaison avec le nombre à deviner
            if (guess < randomNumber) {
                System.out.println("📉 Le nombre est plus grand.");
            }
            else if (guess > randomNumber) {
                System.out.println("📈 Le nombre est plus petit.");
            }
            else {
                found = true; // le joueur a trouvé
                System.out.println("🎉 Bravo ! Tu as gagné en " + attempts + " essais !");
            }
        }

        // Si le joueur n'a pas trouvé après 10 essais
        if (!found) {
            System.out.println("❌ Tu as perdu ! Le nombre était : " + randomNumber);
        }

        scanner.close(); // fermer le scanner
    }
}