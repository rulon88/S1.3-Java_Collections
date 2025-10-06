package level01.exercise03_oop.model;

import level01.exercise03_oop.model.Country;
public class Country {
    private  String name;
    private String capital;

    public Country(String name, String capital){

        this.name = name;
        this.capital = capital;
    }

    public String getName() {
        return name;
    }

    public String getCapital() {
        return capital;
    }

    @Override
    public String toString() {
        return "level01.exercise03_oop.model.Country{" +
                "name='" + getName() + '\'' +
                ", capital='" + getCapital() + '\'' +
                '}';
    }
}
