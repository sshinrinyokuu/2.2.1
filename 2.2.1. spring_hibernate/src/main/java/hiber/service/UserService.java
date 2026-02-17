package hiber.service;

import hiber.model.User;

import java.util.List;

public interface UserService {
    void saveUser(User user);
    List<User> listUsers();
    User findUserByCar(String model, int series);

}
