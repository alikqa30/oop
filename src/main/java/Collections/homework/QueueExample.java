package Collections.homework;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueExample {
    static Queue<Integer> queue = new ArrayDeque<>();
    public static void addElementToTheQueue(int number) {
        for (int i = 0; i < number; i++) {
            System.out.println("Добавить_" + i);
            queue.add(i);
        }
        System.out.println("Добавлено: " + number + " элементов");
    }

    public static void removeElementFromTheQueue(int number) {
        if (!queue.contains(number)) {
            System.out.println("Элемент: " + number + " не найден");
        }else {
            queue.remove(number);
            System.out.println("Элемент: " + number + " удален");
        }
    }

    public static void searchElementInQueue(int number) {
        if (!(queue.contains(number))) {
            System.out.println("Элемент: " + number + " не найден");
        }else {
            System.out.println("Элемент: " + number + " найден");
        }
    }
}