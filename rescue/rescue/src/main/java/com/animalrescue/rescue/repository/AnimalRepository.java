package com.animalrescue.rescue.repository;

import com.animalrescue.rescue.entity.Animal;
import com.animalrescue.rescue.entity.User; // Needed
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByPostType(String postType);    // rescue or adoption

    List<Animal> findByCreatedBy(User user);         //  FIXED
}
