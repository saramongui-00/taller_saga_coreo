package uptc.edu.swii.login.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import uptc.edu.swii.login.model.Login;

import java.util.Optional;

public interface LoginRepository extends MongoRepository<Login, Long> {

    Optional<Login> findByCustomerid(String customerid);
}