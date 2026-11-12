package com.craft.service;

import com.craft.annotation.Audit;
import com.craft.exception.ActorNotFoundException;
import com.craft.exception.DuplicateActorException;
import com.craft.model.Actor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ActorService {

    // In-memory storage: data is lost when the app restarts
    private final List<Actor> actors = new ArrayList<>();

    public ActorService() {
        actors.add(new Actor(1, "John Doe", "Adventure Time"));
        actors.add(new Actor(2, "Jane Smith", "Mystery Island"));
    }

    public List<Actor> getAllActors() {
        return actors;
    }

    public Actor getActorById(int id) {
        return findActor(id);
    }

    @Audit("Creating an actor")
    public Actor createActor(Actor newActor) {
        for (Actor actor : actors) {
            if (actor.getId() == newActor.getId()) {
                throw new DuplicateActorException(newActor.getId());
            }
        }
        actors.add(newActor);
        return newActor;
    }

    @Audit("Replacing an actor")
    public Actor updateActor(int id, Actor updatedActor) {
        Actor actor = findActor(id);
        actor.setName(updatedActor.getName());
        actor.setMovieName(updatedActor.getMovieName());
        return actor;
    }

    @Audit("Partially updating an actor")
    public Actor patchActor(int id, Actor partialActor) {
        Actor actor = findActor(id);
        if (partialActor.getName() != null) {
            actor.setName(partialActor.getName());
        }
        if (partialActor.getMovieName() != null) {
            actor.setMovieName(partialActor.getMovieName());
        }
        return actor;
    }

    @Audit("Deleting an actor")
    public void deleteActor(int id) {
        boolean removed = actors.removeIf(actor -> actor.getId() == id);
        if (!removed) {
            throw new ActorNotFoundException(id);
        }
    }

    private Actor findActor(int id) {
        for (Actor actor : actors) {
            if (actor.getId() == id) {
                return actor;
            }
        }
        throw new ActorNotFoundException(id);
    }

}