package managers;

import domain.Dish;
import domain.Restaurant;
import repository.RestaurantRepository;

import java.util.Collection;
import java.util.Optional;

public class RestaurantManager {
    private final RestaurantRepository repo;

    public RestaurantManager(RestaurantRepository repo) {
        this.repo = repo;
    }

    public Collection<Restaurant> findAll() {
        return repo.findAll();
    }

    public Optional<Restaurant> findByName(String name) {
        return repo.findByName(name);
    }

    public Restaurant save(Restaurant r) {
        return repo.save(r);
    }

    public Optional<Dish> addDish(String restaurantName, Dish dish) {
        var rest = repo.findByName(restaurantName);
        if (rest.isEmpty()) return Optional.empty();
        rest.get().addDishToMenu(dish);
        return Optional.of(dish);
    }
}
