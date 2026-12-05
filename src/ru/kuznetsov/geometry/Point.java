package ru.kuznetsov.geometry;

public class Point implements Cloneable {
    public int x;
    public int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Point clone() {
        try {
            return (Point) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонирование точки не поддерживается", e);
        }
    }

    @Override
    public String toString() {
        return "{" + x + "; " + y + "}";
    }
}
