package com.craft.controller;

import com.craft.model.Actor;
import com.craft.service.ActorService;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/actor")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // READ ALL
    @GetMapping
    public List<Actor> getAllActors() {
        return actorService.getAllActors();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable int id) {
        return actorService.getActorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Actor> createActor(@RequestBody Actor newActor) {
        Actor saved = actorService.createActor(newActor);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // FULL UPDATE (replaces name and movieName)
    @PutMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable int id, @RequestBody Actor updatedActor) {
        return actorService.updateActor(id, updatedActor)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // PARTIAL UPDATE (changes only the fields that were sent)
    @PatchMapping("/{id}")
    public ResponseEntity<Actor> patchActor(@PathVariable int id, @RequestBody Actor partialActor) {
        return actorService.patchActor(id, partialActor)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable int id) {
        if (actorService.deleteActor(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

}
