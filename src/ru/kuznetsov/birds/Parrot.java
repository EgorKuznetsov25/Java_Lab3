package ru.kuznetsov.birds;

import java.util.Random;

public class Parrot extends Bird {
    private final String phrase;
    private final Random random = new Random();

    public Parrot(String phrase) {
        super("Попугай");
        if (phrase == null || phrase.isEmpty()) {
            throw new IllegalArgumentException("Фраза попугая не должна быть пустой");
        }
        this.phrase = phrase;
    }

    @Override
    public void sing() {
        int length = random.nextInt(phrase.length()) + 1;
        System.out.println(phrase.substring(0, length));
    }
}
