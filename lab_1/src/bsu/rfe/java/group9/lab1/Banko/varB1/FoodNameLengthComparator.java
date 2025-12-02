package bsu.rfe.java.group9.lab1.Banko.varB1;

import java.util.Comparator;

public class FoodNameLengthComparator implements Comparator<Food> {
    @Override
    public int compare(Food f1, Food f2) {
        return Integer.compare(f1.getName().length(), f2.getName().length());
    }
}
