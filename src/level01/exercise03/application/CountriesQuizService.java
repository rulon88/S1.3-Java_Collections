package level01.exercise03.application;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.*;
public class CountriesQuizService {

    private Map<String, String> countries = new HashMap<>();

    public void loadCountriesFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                String[] parts = line.split("\\s+", 2);

                if (parts.length == 2) {
                    String country = parts[0].trim();
                    String capital = parts[1].trim();
                    countries.put(country, capital);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Map<String, String> getCountries() {
        return countries;
    }

    public int playQuiz(Scanner sc, String user) {
        int score = 0;

        List<String> countriesList = new ArrayList<>(countries.keySet());
        Random random = new Random();
        for (int i=0; i<10; i++){
            String country = countriesList.get(random.nextInt(countriesList.size()));
            String correctCapital = countries.get(country);

            System.out.print("What is the capital of " + country + "? ");
            String answer = sc.nextLine().trim();

            if(answer.equalsIgnoreCase(correctCapital)){
                System.out.println(" Correct!");
                score++;
            }else {

                System.out.println("Wrong. The correct capital is: " + correctCapital);
            }
        }
        return score;
    }

    public  void saveScore(String user, int score, String filePath) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(filePath,false))){

            bw.write(user + ":" + score);
            bw.newLine();

        }catch (IOException e){
           e.printStackTrace();

        }

    }
}
