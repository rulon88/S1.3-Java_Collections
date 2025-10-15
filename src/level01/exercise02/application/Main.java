package level01.exercise02.application;

import level01.exercise02.service.BankTurnService;
import level01.exercise02.model.BankTurn;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        BankTurn bankService = new BankTurnService();
        bankService.createTurns();

        List<Integer> turns = bankService.getTurns();
        System.out.println("\nTurnos en orden de llegada:");
        System.out.println(turns);

        List<Integer> reversedTurns = bankService.getReversedTurns();
        System.out.println("\nTurnos en orden inverso:");
        System.out.println(reversedTurns);
    }
}
