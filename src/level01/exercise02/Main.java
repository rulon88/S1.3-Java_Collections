package level01.exercise02;

import level01.exercise02.application.BankTurnService;
import level01.exercise02.model.TurnService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        TurnService bankService = new BankTurnService();
        bankService.createTurns();

        List<Integer> turns = bankService.getTurns();
        System.out.println("\nTurnos en orden de llegada:");
        System.out.println(turns);

        List<Integer> reversedTurns = bankService.getReversedTurns();
        System.out.println("\nTurnos en orden inverso:");
        System.out.println(reversedTurns);
    }
}
