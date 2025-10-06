import com.sun.net.httpserver.HttpServer;
import handlers.*;
import repository.*;
import managers.RestaurantManager;

import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        var server = HttpServer.create(new InetSocketAddress(8080), 0);

        var restaurantRepo = new RestaurantRepository();
        var restaurantManager = new RestaurantManager(restaurantRepo);
//        var cartRepo = new CartRepository();
//        var userRepo = new CampusUserRepository();

        server.createContext("/restaurants", new RestaurantHandler(restaurantManager));
//        server.createContext("/cart", new CartHandler(cartRepo, restaurantRepo));
//        server.createContext("/users", new CampusUserHandler(userRepo));

        server.setExecutor(null);
        server.start();
        System.out.println("HTTP server on http://localhost:8080");
    }
}