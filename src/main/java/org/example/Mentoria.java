package org.example;

import java.time.LocalDate;

public class Mentoria extends Conteudo{

    private LocalDate startDate;

    public Mentoria(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Mentoria: Título: " + getTitle() + " Descrição: " + getDescription() + " Data: " + getStartDate();
    }

    @Override
    public double getXp() {
        return XP_PADRAO;
    }
}
