package level01.exercise02.service;

import level01.exercise02.model.BankTurn;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class BankTurnService implements BankTurn {

    private List<Integer> turns;

    public BankTurnService() {
        this.turns = new ArrayList<>();
    }

    @Override
    public void createTurns() {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos turnos hay que generar? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            turns.add(i);
        }
    }

    @Override
    public List<Integer> getTurns() {
        return turns;
    }

    @Override
    public List<Integer> getReversedTurns() {
        List<Integer> reversed = new ArrayList<>();
        ListIterator<Integer> it = turns.listIterator(turns.size());
        while (it.hasPrevious()) {
            reversed.add(it.previous());
        }
        return reversed;
    }
}
