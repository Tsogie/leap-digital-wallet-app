package dev.otgon.Leaf_backend.repository;

import dev.otgon.Leaf_backend.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepo extends JpaRepository<Card, String> {
}
