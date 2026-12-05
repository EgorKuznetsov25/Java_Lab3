package ru.kuznetsov.main;

import ru.kuznetsov.birds.Bird;
import ru.kuznetsov.birds.Cuckoo;
import ru.kuznetsov.birds.Parrot;
import ru.kuznetsov.birds.Sparrow;
import ru.kuznetsov.city.City;
import ru.kuznetsov.city.TwoWayCity;
import ru.kuznetsov.geometry.Point;
import ru.kuznetsov.geometry.Point3D;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        demonstratePower(scanner, args);
        demonstrateBirds(scanner);
        demonstratePoint3D(scanner);
        demonstrateClone();
        demonstrateCities();
        scanner.close();
    }

    private static void demonstratePower(Scanner scanner, String[] args) {
        System.out.println("Задание 7.3. Возведение в степень");
        String x;
        String y;
        if (args != null && args.length >= 2) {
            x = args[0];
            y = args[1];
        } else {
            System.out.print("Введите X: ");
            x = scanner.nextLine();
            System.out.print("Введите Y: ");
            y = scanner.nextLine();
        }
        try {
            System.out.println("Результат: " + PowerCalculator.calculate(x, y));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: X и Y должны быть целыми числами.");
        }
    }

    private static void demonstrateBirds(Scanner scanner) {
        System.out.println("\nЗадание 4.3. Птицы");
        String phrase = readNonEmptyLine(scanner, "Введите фразу для попугая: ");
        Bird[] birds = {new Sparrow(), new Cuckoo(), new Parrot(phrase)};
        for (Bird bird : birds) {
            System.out.print(bird + ": ");
            bird.sing();
        }
    }

    private static void demonstratePoint3D(Scanner scanner) {
        System.out.println("\nЗадание 3.5. Трёхмерная точка");
        while (true) {
            System.out.print("Введите координаты X, Y и Z через пробел: ");
            String[] coordinates = scanner.nextLine().trim().split("\\s+");
            if (coordinates.length != 3) {
                System.out.println("Ошибка: нужно ввести ровно три координаты.");
                continue;
            }
            try {
                int x = Integer.parseInt(coordinates[0]);
                int y = Integer.parseInt(coordinates[1]);
                int z = Integer.parseInt(coordinates[2]);
                Point3D point = new Point3D(x, y, z);
                System.out.println("Точка: " + point);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: координаты должны быть целыми числами.");
            }
        }
    }

    private static void demonstrateClone() {
        System.out.println("\nЗадание 8.4. Клонирование точки");
        Point original = new Point(5, 10);
        Point copy = original.clone();
        copy.x = 20;
        System.out.println("Исходная точка: " + original);
        System.out.println("Копия: " + copy);
    }

    private static void demonstrateCities() {
        System.out.println("\nЗадания 1.10, 2.5, 3.3 и 6.5. Города и дороги");
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoad(b);
        b.addRoad(c);
        c.addRoad(d);
        d.addRoad(e);
        e.addRoad(f);
        f.addRoad(e);
        e.addRoad(d);

        Route route = new Route(f, d);
        System.out.println("Маршрут F -> D: " + route);
        System.out.println("Города маршрута: " + Arrays.toString(route.getRoute()));
        route.setStart(a);
        route.setEnd(f);
        System.out.println("После изменения начала и конца: " + route);
        System.out.println("Есть дорога A -> B: " + a.hasRoadTo(b));
        a.removeRoad(b);
        System.out.println("После удаления дороги A -> B: " + a.hasRoadTo(b));

        System.out.println("\nЗадание 3.3. Двусторонняя дорога");
        TwoWayCity town1 = new TwoWayCity("Город 1");
        City town2 = new City("Город 2");
        town1.addRoad(town2);
        System.out.println("Город 1 -> Город 2: " + town1.hasRoadTo(town2));
        System.out.println("Город 2 -> Город 1: " + town2.hasRoadTo(town1));

        System.out.println("\nЗадание 6.5. Сравнение городов");
        City first = new City("Первый город");
        City second = new TwoWayCity("Второй город");
        first.addRoad(new City("Сосед"));
        second.addRoad(new City("Сосед"));
        System.out.println("Города имеют одинаковые наборы дорог: " + first.equals(second));

        System.out.println("\nЗадание 5.9. Городим");
        City cityA = new City("A");
        City cityB = new City("B");
        City cityC = new TwoWayCity("C");
        City cityD = new TwoWayCity("D");
        City cityE = new City("E");

        cityA.addRoad(cityB);
        cityC.addRoad(cityA);
        cityB.addRoad(cityC);
        cityD.addRoad(cityB);
        cityD.addRoad(cityE);
        cityE.addRoad(cityC);

        System.out.println("B -> A: " + cityB.hasRoadTo(cityA));
        System.out.println("A -> B: " + cityA.hasRoadTo(cityB));
        System.out.println("C -> A: " + cityC.hasRoadTo(cityA));
        System.out.println("B -> C: " + cityB.hasRoadTo(cityC));
        System.out.println("C -> B: " + cityC.hasRoadTo(cityB));
        System.out.println("B -> D: " + cityB.hasRoadTo(cityD));
        System.out.println("D -> B: " + cityD.hasRoadTo(cityB));
        System.out.println("D -> E: " + cityD.hasRoadTo(cityE));
        System.out.println("E -> D: " + cityE.hasRoadTo(cityD));
        System.out.println("E -> C: " + cityE.hasRoadTo(cityC));
        System.out.println("C -> E: " + cityC.hasRoadTo(cityE));
        System.out.println("Маршрут D -> C: " + new Route(cityD, cityC));
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (!line.trim().isEmpty()) {
                return line;
            }
            System.out.println("Строка не должна быть пустой.");
        }
    }
}
