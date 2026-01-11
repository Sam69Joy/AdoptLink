package com.animalrescue.rescue.service;

import com.animalrescue.rescue.entity.Animal;
import com.animalrescue.rescue.entity.User;
import com.animalrescue.rescue.repository.AnimalRepository;
import com.animalrescue.rescue.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private UserRepository userRepository;

    // Save a new animal post
    public Animal addAnimal(Animal animal, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        animal.setCreatedBy(user);
        return animalRepository.save(animal);
    }

    // Get all animals
    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }

    // Get animals by post type
    public List<Animal> getAnimalsByPostType(String postType) {
        return animalRepository.findByPostType(postType);
    }

    // Get animals posted by a specific user
    public List<Animal> getAnimalsByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        return animalRepository.findByCreatedBy(user);
    }

    // Get animal by ID
    public Optional<Animal> getAnimalById(Long id) {
        return animalRepository.findById(id);
    }

    // Delete if the post is owned by the user
    public boolean deleteAnimalIfOwnedByUser(Long animalId, Long userId) {
        Optional<Animal> animalOpt = animalRepository.findById(animalId);
        if (animalOpt.isEmpty()) return false;

        Animal animal = animalOpt.get();
        if (animal.getCreatedBy() == null || !animal.getCreatedBy().getId().equals(userId)) {
            return false;
        }

        animalRepository.deleteById(animalId);
        return true;
    }
}
