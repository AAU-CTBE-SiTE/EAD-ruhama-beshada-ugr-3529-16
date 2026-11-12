package com.craft.controller;

import com.craft.model.Actor;
import com.craft.service.ActorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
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
    public Actor getActorById(@PathVariable int id) {
        return actorService.getActorById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor createActor(@RequestBody Actor newActor) {
        return actorService.createActor(newActor);
    }

    // FULL UPDATE
    @PutMapping("/{id}")
    public Actor updateActor(@PathVariable int id, @RequestBody Actor updatedActor) {
        return actorService.updateActor(id, updatedActor);
    }

    // PARTIAL UPDATE
    @PatchMapping("/{id}")
    public Actor patchActor(@PathVariable int id, @RequestBody Actor partialActor) {
        return actorService.patchActor(id, partialActor);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable int id) {
        actorService.deleteActor(id);
    }

}