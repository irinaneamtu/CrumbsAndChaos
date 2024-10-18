package org.example;

import java.util.Objects;

public class Step {
    int number;
    String instruction;

    public Step(int number, String instruction) {
        this.number = number;
        this.instruction = instruction;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(String name) {
        this.number = number;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Step)) return false;
        Step step = (Step) o;
        return Objects.equals(number, step.number) && Objects.equals(instruction, step.instruction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, instruction);
    }

    @Override
    public String toString() {
        return "Step{" +
                "number='" + number + '\'' +
                ", instruction='" + instruction + '\'' +
                '}';
    }
}
