package guru.qa;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Типы данных

        // Логические
        boolean varBoolean = true;
        //Целочисленные
        byte varByte = 10; // -128..127 (-2^7..(2^7)-1)
        short varShort = 100; // -321768..-321767 (-2^15..(2^15)-1)
        int varInt = 0;
        long varLong = 0L;
        //Числа с плавающей точкой
        float varFloat = 0.0F;
        double varDouble = 0.0;
        // Символ (под копотом тоже число)
        char varChar = 'c';

        String varString = "Selenide";


        // Операторы

        // Математические
        int res = 4 + 4;
        int res1 = 4 - 4;
        int res2 = 4 / 4;
        int res3 = 4 * 4;
        int res4 = 4 % 3;
        int res5 = 1;
        res5 += 1;
        res5 = ++res5;

        int coinNominal = 2;
        String coinCurrency = "rub";


        // Операторы сравнения
        // >, <, >=, <=, !=, ==

        // Логические операторы
        // &&, ||, !, ^
        if((coinNominal == 2) || (coinCurrency.equals("rub"))){
            System.out.println(".");
        } else if (coinCurrency.equals("usa")) {

        }else {
            System.out.println("test");
        }

        switch (coinCurrency){
            case "rub": {
                System.out.println("test");
                break;
            }
            default:{
                System.out.println("test");
            }
        }







    }

}