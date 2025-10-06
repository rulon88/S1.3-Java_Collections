package level01.exercise02.model;

import java.util.List;

public interface TurnService {
    void createTurns();                  // Rellenar lista de enteros
    List<Integer> getTurns();            // Devolver lista original
    List<Integer> getReversedTurns();    // Devolver lista invertida
}
