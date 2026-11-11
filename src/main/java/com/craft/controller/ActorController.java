package com.craft.controller;

import com.craft.model.Actor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/actor")
public class ActorController {

    // In-memory storage: data is lost when the app restarts
    private final List<Actor> actors = new ArrayList<>();

    public ActorController() {
        actors.add(new Actor(1, "John Doe", "Adventure Time"));
        actors.add(new Actor(2, "Jane Smith", "Mystery Island"));
    }

    // READ ALL
    @GetMapping
    public List<Actor> getAllActors() {
        return actors;
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable int id) {
        for (Actor actor : actors) {
            if (actor.getId() == id) {
                return ResponseEntity.ok(actor);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Actor> createActor(@RequestBody Actor newActor) {
        for (Actor actor : actors) {
            if (actor.getId() == newActor.getId()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
        }
        actors.add(newActor);
        return ResponseEntity.status(HttpStatus.CREATED).body(newActor);
    }

    // FULL UPDATE (replaces name and movieName)
    @PutMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable int id, @RequestBody Actor updatedActor) {
        for (Actor actor : actors) {
            if (actor.getId() == id) {
                actor.setName(updatedActor.getName());
                actor.setMovieName(updatedActor.getMovieName());
                return ResponseEntity.ok(actor);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // PARTIAL UPDATE (changes only the fields that were sent)
    @PatchMapping("/{id}")
    public ResponseEntity<Actor> patchActor(@PathVariable int id, @RequestBody Actor partialActor) {
        for (Actor actor : actors) {
            if (actor.getId() == id) {
                if (partialActor.getName() != null) {
                    actor.setName(partialActor.getName());
                }
                if (partialActor.getMovieName() != null) {
                    actor.setMovieName(partialActor.getMovieName());
                }
                return ResponseEntity.ok(actor);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable int id) {
        boolean removed = actors.removeIf(actor -> actor.getId() == id);
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

}