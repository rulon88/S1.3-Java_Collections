package level01.exercise01.application;

import level01.exercise01.model.Month;

import java.util.ArrayList;
import java.util.List;

public class MonthService {

    private List<Month> months = new ArrayList<>();


    public void loadMonths() {
        months.add(new Month("Enero"));
        months.add(new Month("Febrero"));
        months.add(new Month("Marzo"));
        months.add(new Month("Abril"));
        months.add(new Month("Mayo"));
        months.add(new Month("Junio"));
        months.add(new Month("Julio"));
        months.add(new Month("Septiembre"));
        months.add(new Month("Octubre"));
        months.add(new Month("Noviembre"));
        months.add(new Month("Diciembre"));
        months.add(7, new Month("Agosto"));


    }

    public List<Month> getMonths() {
        return months;
    }

}
