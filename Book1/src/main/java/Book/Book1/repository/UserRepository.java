package Book.Book1.repository;

import Book.Book1.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {

    Optional<Users> findByEmail(String email);
}
