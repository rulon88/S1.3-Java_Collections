package level01.exercise03_oop.application;

import level01.exercise03_oop.model.Country;

import java.io.*;
import java.util.*;


public class CountriesQuizService {

    private List<Country> countries = new ArrayList<>();

    public void loadCountriesFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                String[] parts = line.split("\\s+", 2);
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String capital = parts[1].trim();
                    countries.add(new Country(name, capital));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int playQuiz(Scanner sc, String user) {
        int score = 0;
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            Country country = countries.get(random.nextInt(countries.size()));
            System.out.print("What is the capital of " + country.getName() + "? ");
            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase(country.getCapital())) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("✘ Wrong. The correct capital is: " + country.getCapital());
            }
        }
        return score;
    }

    public void saveScore(String user, int score, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(user + " : " + score);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}