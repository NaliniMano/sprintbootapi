package learn.springproj.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import learn.springproj.restapi.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query methods can be added here if needed
    // For example:
    // Optional<User> findByEmail(String email);
    // List<User> findByLastName(String lastName);
}
