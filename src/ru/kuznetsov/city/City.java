package ru.kuznetsov.city;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class City {
    private final String name;
    protected final List<City> roads = new ArrayList<>();

    public City(String name) {
        this(name, new City[0]);
    }

    public City(String name, City... initialRoads) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название города не задано");
        }
        this.name = name;
        if (initialRoads != null) {
            for (City city : initialRoads) {
                addRoad(city);
            }
        }
    }

    public String getName() {
        return name;
    }

    public void addRoad(City city) {
        if (city == null) {
            throw new IllegalArgumentException("Город не задан");
        }
        if (city != this && !hasRoadTo(city)) {
            roads.add(city);
        }
    }

    public void removeRoad(City city) {
        if (city == null) {
            return;
        }
        for (int i = 0; i < roads.size(); i++) {
            if (roads.get(i) == city) {
                roads.remove(i);
                return;
            }
        }
    }

    public List<City> getRoads() {
        return new ArrayList<>(roads);
    }

    public boolean hasRoadTo(City city) {
        for (City road : roads) {
            if (road == city) {
                return true;
            }
        }
        return false;
    }

    private List<String> getRoadNames() {
        List<String> names = new ArrayList<>();
        for (City city : roads) {
            names.add(city.getName());
        }
        Collections.sort(names);
        return names;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof City)) {
            return false;
        }
        City other = (City) obj;
        return getRoadNames().equals(other.getRoadNames());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRoadNames());
    }

    @Override
    public String toString() {
        return name;
    }
}
