package org.example;

public class Curso extends Conteudo {

    private int hours;

    @Override
    public String toString() {
        return "Curso: Título: " + getTitle() + " Descrição: " + getDescription() + " Horas: " + getHours();
    }

    public Curso(int hours) {
        this.hours = hours;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public double getXp() {
        return XP_PADRAO * hours;
    }
}
