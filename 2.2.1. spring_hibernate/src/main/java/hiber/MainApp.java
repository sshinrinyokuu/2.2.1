package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        UserService userService = context.getBean(UserService.class);

        User user1 = new User("U1", "Vitya", "VU1@gmail.com");
        User user2 = new User("U2", "Oleg", "OU2@gmail.com");
        User user3 = new User("U3", "Sanya", "SU3@gmail.com");
        User user4 = new User("U4", "Tolik", "TU4@gmail.com");

        Car car1 = new Car("Honda", 7);
        Car car2 = new Car("BMW", 123);
        Car car3 = new Car("Audi", 412);
        Car car4 = new Car("Mercedes", 532);

        user1.setCar(car1);
        car1.setUser(user1);
        user2.setCar(car2);
        car2.setUser(user2);
        user3.setCar(car3);
        car3.setUser(user3);
        user4.setCar(car4);
        car4.setUser(user4);

        userService.saveUser(user1);
        userService.saveUser(user2);
        userService.saveUser(user3);
        userService.saveUser(user4);

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            System.out.println("Model =" + user.getCar().getModel());
            System.out.println("Series =" + user.getCar().getSeries());
        }
        System.out.println(userService.findUserByCar(car1.getModel(), car1.getSeries()));

        context.close();
    }
}
