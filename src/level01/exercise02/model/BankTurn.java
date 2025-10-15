package level01.exercise02.model;

import java.util.List;

public interface BankTurn {
    void createTurns();
    List<Integer> getTurns();
    List<Integer> getReversedTurns();
}
