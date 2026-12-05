package ru.kuznetsov.birds;

public abstract class Bird {
    private final String name;

    public Bird(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название птицы не задано");
        }
        this.name = name;
    }

    public abstract void sing();

    @Override
    public String toString() {
        return name;
    }
}
