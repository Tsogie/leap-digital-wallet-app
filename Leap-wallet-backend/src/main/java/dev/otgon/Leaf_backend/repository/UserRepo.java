package dev.otgon.Leaf_backend.repository;

import dev.otgon.Leaf_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepo extends JpaRepository<User, UUID> {
}
