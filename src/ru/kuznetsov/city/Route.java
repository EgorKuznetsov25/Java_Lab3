package ru.kuznetsov.city;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class Route {
    private City start;
    private City end;

    public Route(City start, City end) {
        setStart(start);
        setEnd(end);
    }

    public City getStart() {
        return start;
    }

    public void setStart(City start) {
        if (start == null) {
            throw new IllegalArgumentException("Начальный город не задан");
        }
        this.start = start;
    }

    public City getEnd() {
        return end;
    }

    public void setEnd(City end) {
        if (end == null) {
            throw new IllegalArgumentException("Конечный город не задан");
        }
        this.end = end;
    }

    public City[] getRoute() {
        List<City> path = findPath();
        return path.toArray(new City[0]);
    }

    public boolean isFound() {
        return !findPath().isEmpty();
    }

    private List<City> findPath() {
        Deque<City> queue = new ArrayDeque<>();
        Map<City, City> previous = new IdentityHashMap<>();
        queue.addLast(start);
        previous.put(start, null);

        while (!queue.isEmpty()) {
            City current = queue.removeFirst();
            if (current == end) {
                break;
            }
            for (City next : current.getRoads()) {
                if (!previous.containsKey(next)) {
                    previous.put(next, current);
                    queue.addLast(next);
                }
            }
        }

        if (!previous.containsKey(end)) {
            return Collections.emptyList();
        }

        List<City> path = new ArrayList<>();
        City current = end;
        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    @Override
    public String toString() {
        City[] path = getRoute();
        if (path.length == 0) {
            return "маршрут не найден";
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < path.length; i++) {
            if (i > 0) {
                result.append(" -> ");
            }
            result.append(path[i].getName());
        }
        return result.toString();
    }
}
