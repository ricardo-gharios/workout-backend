package ru.rikardo;

public interface WorkoutRepository {

    boolean existsByName(String name);
}
