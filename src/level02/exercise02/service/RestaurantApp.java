package level02.exercise02.service;

import level02.exercise02.model.Restaurant;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class RestaurantApp {


    public void run() {
        Comparator<Restaurant> comparator = Comparator
                .comparing(Restaurant::getName)
                .thenComparing(Comparator.comparingInt(Restaurant::getRating).reversed()); //

        Set<Restaurant> restaurants = new TreeSet<>(comparator);

        restaurants.add(new Restaurant("El Asador", 5));
        restaurants.add(new Restaurant("El Asador", 4));
        restaurants.add(new Restaurant("La Parrilla",5));


        for (Restaurant r : restaurants) {
            System.out.println("nom: " + r.getName() + ", puntuació: " + r.getRating());
        }

        Restaurant r1 = new Restaurant("El Asador", 5);
        int codigo = r1.hashCode();

    }
}