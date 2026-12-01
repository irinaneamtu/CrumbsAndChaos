package com.crumbsandchaos.ingredient;

/** Unit of measure. Recipe quantities and shopping list quantities use the ingredient's unit. */
public enum Unit {
    G("g"),
    KG("kg"),
    ML("ml"),
    L("l"),
    PCS("pcs"),
    TBSP("tbsp"),
    TSP("tsp");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
