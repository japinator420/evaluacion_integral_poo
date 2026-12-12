package ui;

import repository.PersonajeRepository;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            LectorConsola lector = new LectorConsola(scanner);
            PersonajeRepository repository = new PersonajeRepository();
            ConsolaUI ui = new ConsolaUI(repository, lector);
            ui.iniciar();
        }
    }
}