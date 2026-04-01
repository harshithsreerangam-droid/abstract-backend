package com.abstractapp.delivery.config;

import com.abstractapp.delivery.model.FoodItem;
import com.abstractapp.delivery.model.Restaurant;
import com.abstractapp.delivery.repository.FoodItemRepository;
import com.abstractapp.delivery.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Override
    public void run(String... args) throws Exception {
        if (restaurantRepository.count() == 0) {
            Restaurant r1 = new Restaurant();
            r1.setName("Burger King");
            r1.setImage("https://images.unsplash.com/photo-1571091718767-18b5b1457add?q=80&w=2072&auto=format&fit=crop");
            r1.setRating(4.8);
            r1.setReviews(1240);
            r1.setDeliveryTime("20-30 min");
            r1.setTags("American • Burgers");
            restaurantRepository.save(r1);

            Restaurant r2 = new Restaurant();
            r2.setName("Pizza Hut");
            r2.setImage("https://images.unsplash.com/photo-1604381536136-ab8c03565f12?q=80&w=1954&auto=format&fit=crop");
            r2.setRating(4.5);
            r2.setReviews(890);
            r2.setDeliveryTime("30-40 min");
            r2.setTags("Italian • Pizza");
            restaurantRepository.save(r2);

            Restaurant r3 = new Restaurant();
            r3.setName("Green Bowl");
            r3.setImage("https://images.unsplash.com/photo-1546069901-ba9599a7e63c?q=80&w=2080&auto=format&fit=crop");
            r3.setRating(4.9);
            r3.setReviews(450);
            r3.setDeliveryTime("15-25 min");
            r3.setTags("Healthy • Salads");
            restaurantRepository.save(r3);

            // FOOD ITEMS
            FoodItem f1 = new FoodItem();
            f1.setName("Classic Cheeseburger");
            f1.setRestaurant(r1);
            f1.setPrice(299.00);
            f1.setImage("https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=1999&auto=format&fit=crop");
            f1.setDescription("Our classic cheeseburger is made with a 100% beef patty, topped with American cheese, crisp lettuce, ripe tomatoes, onions, pickles, and our signature sauce, served on a toasted sesame seed bun.");
            f1.setIngredients(List.of("Beef Patty", "Sesame Bun", "American Cheese", "Lettuce", "Tomato", "Onion", "Pickles", "Signature Sauce"));
            f1.setCalories("550");
            f1.setProtein("25g");
            f1.setFat("32g");
            f1.setCarbs("40g");
            foodItemRepository.save(f1);

            FoodItem f2 = new FoodItem();
            f2.setName("Margherita Pizza");
            f2.setRestaurant(r2);
            f2.setPrice(499.00);
            f2.setImage("https://images.unsplash.com/photo-1574071318508-1cdbab80d002?q=80&w=2069&auto=format&fit=crop");
            f2.setDescription("Authentic Neapolitan pizza made with San Marzano tomatoes, mozzarella cheese, fresh basil, salt, and extra-virgin olive oil.");
            f2.setIngredients(List.of("Pizza Dough", "San Marzano Tomatoes", "Mozzarella", "Fresh Basil", "Olive Oil", "Sea Salt"));
            f2.setCalories("820");
            f2.setProtein("34g");
            f2.setFat("28g");
            f2.setCarbs("98g");
            foodItemRepository.save(f2);
            
            FoodItem f3 = new FoodItem();
            f3.setName("Quinoa Avocado Salad");
            f3.setRestaurant(r3);
            f3.setPrice(349.00);
            f3.setImage("https://images.unsplash.com/photo-1512621776951-a57141f2eefd?q=80&w=2070&auto=format&fit=crop");
            f3.setDescription("A refreshing, healthy salad packed with protein-rich quinoa, creamy avocado chunks, cherry tomatoes, red onion, and a zesty lime vinaigrette.");
            f3.setIngredients(List.of("Quinoa", "Avocado", "Cherry Tomatoes", "Red Onion", "Lime Juice", "Cilantro", "Olive Oil"));
            f3.setCalories("420");
            f3.setProtein("12g");
            f3.setFat("24g");
            f3.setCarbs("38g");
            foodItemRepository.save(f3);
        }
    }
}
