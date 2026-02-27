package com.example.mscard.Repository;

import com.example.mscard.Entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, Long> {
  Optional <CardEntity> findCardEntitiesByPan (String pan);
  List<CardEntity> findCardEntitiesByExpiryDate(LocalDate expiryDate);
}
