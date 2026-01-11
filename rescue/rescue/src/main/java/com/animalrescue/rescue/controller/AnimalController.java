package com.animalrescue.rescue.controller;

import com.animalrescue.rescue.entity.Animal;
import com.animalrescue.rescue.entity.User;
import com.animalrescue.rescue.service.AnimalService;
import com.animalrescue.rescue.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private UserService userService;

    // Create a new animal post
    @PostMapping
    public ResponseEntity<?> createAnimal(@RequestBody Animal animal, @RequestParam Long userId) {
        Optional<User> userOptional = userService.getUserById(userId);

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with ID " + userId + " not found.");
        }

        Animal savedAnimal = animalService.addAnimal(animal, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAnimal);
    }

    // Get all animals
    @GetMapping
    public ResponseEntity<List<Animal>> getAllAnimals() {
        return ResponseEntity.ok(animalService.getAllAnimals());
    }

    // Get animals by post type
    @GetMapping("/post-type/{postType}")
    public ResponseEntity<List<Animal>> getAnimalsByPostType(@PathVariable String postType) {
        return ResponseEntity.ok(animalService.getAnimalsByPostType(postType));
    }

    // Get animals created by a specific user
    @GetMapping("/created-by/{userId}")
    public ResponseEntity<?> getAnimalsByUserId(@PathVariable Long userId) {
        Optional<User> userOptional = userService.getUserById(userId);
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with ID " + userId + " not found.");
        }

        return ResponseEntity.ok(animalService.getAnimalsByUserId(userId));
    }

    // Get animal by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getAnimalById(@PathVariable Long id) {
        Optional<Animal> animalOptional = animalService.getAnimalById(id);
        return animalOptional
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Animal with ID " + id + " not found."));
    }

    // Delete post only if it belongs to that user
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnimal(@PathVariable Long id, @RequestParam Long userId) {
        boolean deleted = animalService.deleteAnimalIfOwnedByUser(id, userId);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You are not allowed to delete this post or it was not created by you.");
        }
        return ResponseEntity.ok("Animal with ID " + id + " deleted successfully.");
    }
}
