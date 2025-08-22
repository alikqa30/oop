package oop;

import oop.data.*;

import java.util.ArrayList;
import java.util.List;

import static oop.data.Country.RU;

public class Main {
    public static void main(String[] args) {
        invoke(new VisaCard());
        List<String> aList = new ArrayList<>();
    }

    public static void invoke(Card card) {
        card.setBalance(100);
        card.payInCountry(RU, 75);
        System.out.println("Current balance :" + card.getBalance());
    }
}
