package dev.otgon.Leaf_backend.repository;

import dev.otgon.Leaf_backend.entity.QrToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QrTokenRepo extends JpaRepository<QrToken, String> {
}


