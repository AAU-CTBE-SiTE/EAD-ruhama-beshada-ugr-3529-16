package com.craft.service;

import com.craft.model.Actor;
import com.craft.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // READ ALL
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    // READ ONE
    public Optional<Actor> getActorById(int id) {
        return actorRepository.findById(id);
    }

    // CREATE
    public Actor createActor(Actor newActor) {
        newActor.setId(0);
        return actorRepository.save(newActor);
    }

    // FULL UPDATE
    public Optional<Actor> updateActor(int id, Actor updatedActor) {
        return actorRepository.findById(id).map(actor -> {
            actor.setName(updatedActor.getName());
            actor.setMovieName(updatedActor.getMovieName());
            return actorRepository.save(actor);
        });
    }

    // PARTIAL UPDATE
    public Optional<Actor> patchActor(int id, Actor partialActor) {
        return actorRepository.findById(id).map(actor -> {
            if (partialActor.getName() != null) {
                actor.setName(partialActor.getName());
            }
            if (partialActor.getMovieName() != null) {
                actor.setMovieName(partialActor.getMovieName());
            }
            return actorRepository.save(actor);
        });
    }

    // DELETE
    public boolean deleteActor(int id) {
        if (actorRepository.existsById(id)) {
            actorRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
