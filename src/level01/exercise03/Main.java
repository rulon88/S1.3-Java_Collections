package level01.exercise03;

import level01.exercise03.application.CountriesQuizService;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        CountriesQuizService service = new CountriesQuizService();

        // cargar países desde el fichero
        service.loadCountriesFromFile("src/level01/exercise03/resources/countries.txt");

        // try-with-resources para cerrar Scanner automáticamente
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Input your name: ");
            String user = sc.nextLine().trim();

            // lanzar quiz y obtener puntuación
            int score;
            score = service.playQuiz(sc, user);

            // guardar resultado en classification.txt
            service.saveScore(user, score, "src/level01/exercise03/resources/classification.txt");

            System.out.println();
            System.out.println("Thank you for playing!");
            System.out.println(user + ", your final score is: " + score);
            System.out.println("\nResult saved in classification.txt ");
        }
    }
}
