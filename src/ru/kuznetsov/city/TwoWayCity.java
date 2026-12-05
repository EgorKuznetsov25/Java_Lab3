package ru.kuznetsov.city;

public class TwoWayCity extends City {
    public TwoWayCity(String name) {
        super(name);
    }

    @Override
    public void addRoad(City city) {
        super.addRoad(city);
        if (city != this && !city.hasRoadTo(this)) {
            city.addRoad(this);
        }
    }

    @Override
    public void removeRoad(City city) {
        super.removeRoad(city);
        if (city != null && city.hasRoadTo(this)) {
            city.removeRoad(this);
        }
    }
}
