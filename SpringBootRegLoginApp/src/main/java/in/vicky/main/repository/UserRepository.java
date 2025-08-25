package in.vicky.main.repository;
// repository layer is known as DAO layer
import org.springframework.data.jpa.repository.JpaRepository;

import in.vicky.main.entities.User;


public interface UserRepository extends JpaRepository<User, Integer> {
	
	User findByEmail(String email);
}
