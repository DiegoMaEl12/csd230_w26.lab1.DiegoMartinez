package csd230.lab1.repositories;

import csd230.lab1.entities.MagazineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MagazineEntityRepository extends JpaRepository<MagazineEntity, Long> {
    Optional<MagazineEntity> findById(Long id);
}