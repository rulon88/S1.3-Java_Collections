package level02.exercise01;

import level02.exercise01.application.RestaurantApp;
import level02.exercise01.model.Restaurant;
import java.util.HashSet;
import java.util.Set;



    public class Main {
        public static void main(String[] args) {
            // Motor de arranque → delega en RestaurantApp
            new RestaurantApp().run();
        }
    }
