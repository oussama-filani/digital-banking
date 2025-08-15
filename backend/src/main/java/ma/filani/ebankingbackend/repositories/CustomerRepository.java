package ma.filani.ebankingbackend.repositories;

import ma.filani.ebankingbackend.entities.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    List<Customer> findByNameContainingIgnoreCase(String keyword);
}
