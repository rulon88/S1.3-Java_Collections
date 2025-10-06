package level01.exercise03;

import level01.exercise03.application.CountriesQuizService;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        CountriesQuizService service = new CountriesQuizService();


        service.loadCountriesFromFile("src/level01/exercise03/resources/countries.txt");


        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Input your name: ");
            String user = sc.nextLine().trim();


            int score;
            score = service.playQuiz(sc, user);


            service.saveScore(user, score, "src/level01/exercise03/resources/classification.txt");

            System.out.println();
            System.out.println("Thank you for playing!");
            System.out.println(user + ", your final score is: " + score);
            System.out.println("\nResult saved in classification.txt ");
        }
    }
}
