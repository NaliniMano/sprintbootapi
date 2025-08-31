package learn.springproj.restapi.service;

import java.util.List;
import learn.springproj.restapi.entity.User;

public interface UserService {
    
    // Create a new user
    User createUser(User user);

    // Get user by ID
    User getUserById(Long id);

    // Get all users
    List<User> getAllUsers();

    // Update user
    User updateUser(User user);

    // Delete user by ID
    void deleteUser(Long id);
}
