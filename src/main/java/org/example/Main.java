package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args)
    {

        Mentoria mentoria = new Mentoria(LocalDate.parse("2020-01-01"));
        mentoria.setDescription("Aprendendo orientação a objetos");
        mentoria.setTitle("Mentoria de Java");

        Curso curso = new Curso(10);
        curso.setDescription("Curso de programação");
        curso.setTitle("Curso 1");

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setDescription("Bootcamp de Java");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(mentoria);

        Dev dev = new Dev("Ricardo");
        dev.inscreverBootcamp(bootcamp);
        dev.progredir();
        System.out.println(dev.getConteudoInscritos());
        System.out.println(dev.getConteudoConcluidos());
        System.out.println(dev.calcularTotalXp());

    }
}