package guru.qa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class collections {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        stringList.add("dima");
        stringList.addAll(Arrays.asList("dsd", "sdds"));
        stringList.get(0);
        stringList.stream()
                .filter(s -> s.equals("petr"))
                .map(s -> s.toUpperCase());

    }
}
