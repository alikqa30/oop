package Collections.homework;

import java.io.FilterOutputStream;
import java.util.HashSet;
import java.util.Set;

public class SetListExample {
     static Set<String> setList = new HashSet<>();
    public static void getSetList() {
        setList.add("Alik");
        setList.add("Teo");
        setList.add("Alina");
        setList.add("Tanay");
        setList.add("Tanay");

        for (String item : setList){
            System.out.println(item);
        }
        System.out.println(setList.size());
    }

    public static void addItemInSetList(String name) {
        boolean added = setList.add(name);
        if (added){
            System.out.println("Добавлен элемент " + name);
        }else {
            System.out.println("Элемент уже есть в списке");
        }
    }

    public static void removeItemFromSetList(String name) {
        boolean removeItem = setList.remove(name);
        if (removeItem){
            System.out.println("Элемент " + name + " удален");
        }else {
            System.out.println("Элемент отсутствует в списке");
        }
    }

    public static void containsItemInSetList(String name) {
        boolean ckecked = setList.contains(name);
        if (ckecked){
            System.out.println("Элемент " + name + " есть в списке");
        }else {
            System.out.println("Элемент " + name + " отсутствует в списке");
        }
    }
}
