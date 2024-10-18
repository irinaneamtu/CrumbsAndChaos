package org.example;

import java.util.Objects;

public class Ingredient {
    String name;
    String color;

    public Ingredient(String name, String color) {
        this.name = name;
        this.color = color;
    }
    public Ingredient(String name) {
        this.name = name;
        this.color = "";
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ingredient)) return false;
        Ingredient that = (Ingredient) o;
        return Objects.equals(name, that.name) && Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, color);
    }

    @Override
    public String toString() {
        return "Ingredient{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
