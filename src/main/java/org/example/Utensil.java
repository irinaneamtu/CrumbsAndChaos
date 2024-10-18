package org.example;

import java.util.Objects;

public class Utensil {
    String name;
   // Storage storage;

    public Utensil(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Utensil)) return false;
        Utensil utensil = (Utensil) o;
        return Objects.equals(name, utensil.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Utensil{" +
                "name='" + name + '\'' +
                '}';
    }
}
