package org.example;

import java.util.HashMap;
import java.util.Objects;

public class Test {
    HashMap<Ingredient, Double> quantities;

    public Test(HashMap<Ingredient, Double> quantities) {
        this.quantities = quantities;
    }

    public HashMap<Ingredient, Double> getQuantities() {
        return quantities;
    }

    public void setQuantities(HashMap<Ingredient, Double> quantities) {
        this.quantities = quantities;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Test)) return false;
        Test test = (Test) o;
        return Objects.equals(quantities, test.quantities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(quantities);
    }

    @Override
    public String toString() {
        return "Test{" +
                "quantities=" + quantities +
                '}';
    }
}
