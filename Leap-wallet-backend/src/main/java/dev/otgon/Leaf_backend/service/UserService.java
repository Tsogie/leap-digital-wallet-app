package dev.otgon.Leaf_backend.service;

import dev.otgon.Leaf_backend.dto.UserDto;
import dev.otgon.Leaf_backend.entity.User;
import dev.otgon.Leaf_backend.entity.Card;
import dev.otgon.Leaf_backend.mapper.UserMapper;
import dev.otgon.Leaf_backend.repository.CardRepo;
import dev.otgon.Leaf_backend.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final CardRepo cardRepo;

    public UserService(UserRepo userRepo, CardRepo cardRepo) {
        this.userRepo = userRepo;
        this.cardRepo = cardRepo;
    }

    public User createNewUser(UserDto userDto) {
        User addedUser = UserMapper.mapToUse(userDto);

        Card card = new Card();
        card.setId(UUID.randomUUID().toString());
        card.setBalance(10.0);


        card.setUser(addedUser);
        addedUser.setCard(card);

        return userRepo.save(addedUser);
    }


}
