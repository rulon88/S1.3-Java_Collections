package level02.exercise01.application;
import level02.exercise01.model.Restaurant;
import java.util.HashSet;
import java.util.Set;

public class RestaurantApp {
    public void run() {
        Set<Restaurant> restaurants = new HashSet<>();

        restaurants.add(new Restaurant("El Asador", 5));
        restaurants.add(new Restaurant("El Asador", 4));
        restaurants.add(new Restaurant("El Asador", 5)); // duplicado

        System.out.println("Cantidad de restaurantes: " + restaurants.size());
        for (Restaurant r : restaurants) {
            System.out.println(r);
        }
    }
}