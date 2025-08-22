package Collections.homework;

import java.util.ArrayList;

public class ArrayListExample {
    static ArrayList<String> array = new ArrayList<>();
    static {
        array.add("Tomsk");
        array.add("Omsk");
        array.add("Moscow");
        array.add("Barnaul");
        array.add("Tambow");
    }
    public static void getAllArrayList() {
        for (String element : array) {
            System.out.println(element);
        }
    }

    public static void removeItemFromArrayList(String city) {
        boolean removed = array.remove(city);
        if (removed){
            System.out.println("Элемент " + city + " удален");
        }else {
            System.out.println("Элемент не найден");
        }
    }

    public static void addItemInArrayList(Integer index, String newItem){
        if(index >= 0 && index < array.size()){
            array.set(index, newItem);
            System.out.println("Элемент " + index + " изменен на " + newItem);
        }else {
            System.out.println("Ошибка - индекс " + index + " вне диапазона");
        }
    }
}
