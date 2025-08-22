package Collections.homework;

import java.util.HashMap;
import java.util.Map;

public class MapLisrExample {
    static Map<String, Integer> map = new HashMap<>();

    public static void getMapList(Integer number, String name) {
        for (int i = 0; i < number; i++){
            map.put("Элемент с номером " + i + " добавлен", i);
        }
        System.out.println("Добавление элемента " + number);

        for (Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + "->" + entry.getValue());
        }
    }

    public static void removeItemFromMapList(Integer key) {
        String num = "Элемент с номером " + key + " добавлен";
        if (map.containsKey(num)){
            map.remove(num);
            System.out.println("");
            System.out.println("Элемент под номером " + key + " удален");
            System.out.println("");
            for (Map.Entry<String, Integer> entry : map.entrySet()){
                System.out.println(entry.getKey() + "->" + entry.getValue());
            }
        }else {
            System.out.println("Элемент под номером " + key + " отсутствует");
        }
    }
}