package Book.Book1.service;

import Book.Book1.entity.Users;
import Book.Book1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public boolean login(String email, String password) {

        Optional<Users> user = userRepository.findByEmail(email);

        if(user.isPresent()) {
            return user.get().getPassword().equals(password);
        }
        return false;
    }
}

