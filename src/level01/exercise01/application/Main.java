package level01.exercise01.application;

import level01.exercise01.service.MonthService;
import level01.exercise01.model.Month;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        MonthService service = new MonthService();


        service.loadMonths();


        List<Month> months = service.getMonths();
        System.out.println("ArrayList con los meses en orden:");
        System.out.println(months);


        Set<Month> monthSet = new HashSet<>(months);


        System.out.println("\nRecorrido con for-each:");
        for (Month m : monthSet) {
            System.out.println(m);
        }


        System.out.println("\nRecorrido con iterador:");
        Iterator<Month> it = monthSet.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
