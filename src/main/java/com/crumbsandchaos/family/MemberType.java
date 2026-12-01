package com.crumbsandchaos.family;

import java.math.BigDecimal;

/** Adults eat one portion, children half a portion. */
public enum MemberType {
    ADULT("Adult", new BigDecimal("1.0")),
    CHILD("Child", new BigDecimal("0.5"));

    private final String label;
    private final BigDecimal portionFactor;

    MemberType(String label, BigDecimal portionFactor) {
        this.label = label;
        this.portionFactor = portionFactor;
    }

    public String getLabel() {
        return label;
    }

    public BigDecimal getPortionFactor() {
        return portionFactor;
    }
}
