package ma.filani.ebankingbackend.services;

import ma.filani.ebankingbackend.dtos.CreateUserRequest;
import ma.filani.ebankingbackend.entities.User;

public interface UserService {
    User createUser(CreateUserRequest request);
}
