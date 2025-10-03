package dev.otgon.Leaf_backend.mapper;

import dev.otgon.Leaf_backend.dto.UserDto;
import dev.otgon.Leaf_backend.entity.User;

public class UserMapper {

    public static User mapToUse(UserDto userDto) {

        return new User(
                userDto.getId() != null ? userDto.getId().toString() : java.util.UUID.randomUUID().toString(),
                userDto.getUsername(),
                userDto.getEmail(),
                userDto.getCreatedAt(),
                userDto.getUpdatedAt()
        );
    }
}
