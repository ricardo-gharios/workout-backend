package ru.rikardo;

public class WorkoutService {

    private final WorkoutRepository repository;

    public WorkoutService(WorkoutRepository repository) {
        this.repository = repository;
    }

    public boolean isWorkoutAvailable(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Workout name must not be blank");
        }
        return repository.existsByName(name);
    }
}