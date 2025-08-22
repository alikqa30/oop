package guru.qa;

public class array {
    public static void main(String[] args) {

        // FOR I
        int[] array = {2, 3, 5, -1, 78, -21};
        //String[] newString = new String[]{"dima", "alik"};
        for (int i = 0; i < array.length; i++) {
            if (array[i] != -1) {
                continue;
            }
            // сложное вычисление
            System.out.println("ура, нашли: " + array);
            break;
        }

        //
        for (int i = array.length-1;i>=0;i--){
            System.out.println(array[i]);
        }

        // WHILE
        int index = 0;
        while (index < array.length) {
            System.out.println(array.length);
            index++;
        }

        // FOR EACH
        for (int var : array) {
            System.out.println(var);
        }
    }
}
