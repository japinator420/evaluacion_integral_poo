package ui;

import model.Arquero;
import model.Clerigo;
import model.Guerrero;
import model.Mago;
import model.Personaje;
import model.Personaje.TipoClase;
import model.Picaro;
import repository.PersonajeRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import service.Mazmorra;
import service.SistemaCombate;

public class ConsolaUI {
    private final PersonajeRepository repository;
    private final LectorConsola lector;

    public ConsolaUI(PersonajeRepository repository, LectorConsola lector) {
        this.repository = repository;
        this.lector = lector;
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenu();
            int opcion = lector.leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> crearPersonaje();
                case 2 -> listarPersonajes();
                case 3 -> eliminarPersonaje();
                case 4 -> entrenarPersonaje();
                case 5 -> combatirPersonajes();
                case 6 -> explorarMazmorra();
                case 7 -> mostrarEstadisticasGenerales();
                case 0 -> {
                    ejecutando = false;
                    System.out.println("Saliendo del creador de personajes.");
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n=== CREADOR DE PERSONAJES ===");
        System.out.println("1. Crear personaje");
        System.out.println("2. Listar personajes");
        System.out.println("3. Eliminar personaje por ID");
        System.out.println("4. Entrenar personaje");
        System.out.println("5. Combatir personajes");
        System.out.println("6. Explorar mazmorra");
        System.out.println("7. Estadísticas generales de personajes");
        System.out.println("0. Salir");
    }
    // ===== ESTADISTICAS GENERALES - ANDREU RANGEL =====

private void mostrarEstadisticasGenerales() {

    try {
        List<Personaje> personajes = repository.listarTodos();

        if (personajes.isEmpty()) {
            System.out.println("\nNo hay personajes registrados.");
            return;
        }

        int total = personajes.size();

        int guerreros = 0;
        int magos = 0;
        int picaros = 0;
        int arqueros = 0;
        int clerigos = 0;

        double sumaNiveles = 0;
        double sumaHP = 0;
        double sumaPoder = 0;

        Personaje mayorNivel = personajes.get(0);

        for (Personaje p : personajes) {

            switch (p.getTipoClase()) {
                case GUERRERO -> guerreros++;
                case MAGO -> magos++;
                case PICARO -> picaros++;
                case ARQUERO -> arqueros++;
                case CLERIGO -> clerigos++;
            }

            sumaNiveles += p.getNivel();
            sumaHP += p.getHpBase();
            sumaPoder += p.calcularPoderCombate();

            if (p.getNivel() > mayorNivel.getNivel()) {
                mayorNivel = p;
            }
        }

        System.out.println("\n========================================");
        System.out.println("       ESTADISTICAS GENERALES");
        System.out.println("       ANDREU RANGEL");
        System.out.println("========================================");

        System.out.println("\n--- RESUMEN GENERAL ---");
        System.out.println("Total de personajes: " + total);

        System.out.println("\n--- PERSONAJES POR CLASE ---");
        System.out.println("Guerreros: " + guerreros);
        System.out.println("Magos: " + magos);
        System.out.println("Picaros: " + picaros);
        System.out.println("Arqueros: " + arqueros);
        System.out.println("Clerigos: " + clerigos);

        System.out.println("\n--- PROMEDIOS GENERALES ---");

        System.out.printf("Nivel promedio: %.2f%n",
                sumaNiveles / total);

        System.out.printf("HP maximo promedio: %.2f%n",
                sumaHP / total);

        System.out.printf("Poder de combate promedio: %.2f%n",
                sumaPoder / total);

        System.out.println("\n--- PERSONAJE DESTACADO ---");
        System.out.println("Nombre: " + mayorNivel.getNombre());
        System.out.println("Clase: " + mayorNivel.getTipoClase());
        System.out.println("Nivel: " + mayorNivel.getNivel());

        System.out.println("\n========================================");
        System.out.println("    FIN DE ESTADISTICAS GENERALES");
        System.out.println("========================================");

    } catch (SQLException e) {
        System.out.println(
                "Error al consultar estadísticas: " + e.getMessage()
        );
    }
}

    private void crearPersonaje() {
        while (true) {
            try {
                TipoClase tipo = lector.leerTipoClase();
                String nombre = lector.leerTexto("Nombre: ");
                int nivel = lector.leerEntero("Nivel: ");
                int hpBase = lector.leerEntero("HP base: ");
                int atkBase = lector.leerEntero("ATK base: ");
                int defBase = lector.leerEntero("DEF base: ");

                Personaje personaje = switch (tipo) {
                    case GUERRERO -> {
                        int fuerza = lector.leerEntero("Fuerza: ");
                        int armadura = lector.leerEntero("Armadura: ");
                        yield new Guerrero(null, nombre, nivel, hpBase, atkBase, defBase, fuerza, armadura);
                    }
                    case MAGO -> {
                        int manaMax = lector.leerEntero("Maná máximo: ");
                        int poderMagico = lector.leerEntero("Poder mágico: ");
                        yield new Mago(null, nombre, nivel, hpBase, atkBase, defBase, manaMax, poderMagico);
                    }
                    case PICARO -> {
                        int agilidad = lector.leerEntero("Agilidad: ");
                        BigDecimal probCritico = lector.leerBigDecimal("Prob. crítico (1 - 100): ");
                        yield new Picaro(null, nombre, nivel, hpBase, atkBase, defBase, agilidad, probCritico);
                    }
                    case ARQUERO -> {
                        int precision = lector.leerEntero("Precisión: ");
                        int alcance = lector.leerEntero("Alcance: ");
                        yield new Arquero(null, nombre, nivel, hpBase, atkBase, defBase, precision, alcance);
                    }
                    case CLERIGO -> {
                        int fe = lector.leerEntero("Fe: ");
                        int poderCuracion = lector.leerEntero("Poder de curación: ");
                        yield new Clerigo(null, nombre, nivel, hpBase, atkBase, defBase, fe, poderCuracion);
                    }
                };

                if (repository.guardar(personaje)) {
                    System.out.println("Personaje guardado con ID #" + personaje.getId());
                }
                return;

            } catch (IllegalArgumentException e) {
                System.out.println("Dato inválido: " + e.getMessage() + " Intenta de nuevo.");
            } catch (SQLException e) {
                System.out.println("Error de base de datos al guardar: " + e.getMessage());
                return;
            }
        }
    }

    private void listarPersonajes() {
        try {
            List<Personaje> personajes = repository.listarTodos();
            if (personajes.isEmpty()) {
                System.out.println("No hay personajes registrados.");
                return;
            }
            System.out.println("\n--- PERSONAJES REGISTRADOS ---");
            for (Personaje p : personajes) {
                System.out.println(p.formatearFichaBase());
                System.out.println("   " + p.getDetalleEstadisticas());
                System.out.println("   Poder: " + p.calcularPoderCombate() + " | " + p.describirAccionPrincipal());
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar personajes: " + e.getMessage());
        }
    }

    private void eliminarPersonaje() {
        int id = lector.leerEntero("ID del personaje a eliminar: ");
        try {
            if (repository.eliminarPorId(id)) {
                System.out.println("Personaje #" + id + " eliminado.");
            } else {
                System.out.println("No se encontró ningún personaje con ID #" + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar personaje: " + e.getMessage());
        }
    }

    private void entrenarPersonaje() {
        try {
            List<Personaje> personajes = repository.listarTodos();

            if (personajes.isEmpty()) {
                System.out.println("No hay personajes registrados para entrenar.");
                return;
            }

            System.out.println("\n--- SELECCIONAR PERSONAJE ---");

            for (Personaje p : personajes) {
                System.out.println(p.formatearFichaBase());
            }

            int id = lector.leerEntero("\nID del personaje que deseas entrenar: ");

            Personaje personaje = buscarPersonajePorId(personajes, id);

            if (personaje == null) {
                System.out.println("No se encontró un personaje con ese ID.");
                return;
            }

            System.out.println("\n--- ENTRENAMIENTO ---");
            System.out.println(personaje.formatearFichaBase());
            System.out.println("1. Entrenamiento físico (+2 ATK)");
            System.out.println("2. Entrenamiento defensivo (+2 DEF y +10 HP)");
            System.out.println("3. Entrenamiento especializado (+2 atributo de clase)");
            System.out.println("4. Subir de nivel");
            System.out.println("0. Cancelar");

            int opcion = lector.leerEntero("Selecciona el entrenamiento: ");

            switch (opcion) {
                case 1 -> personaje.entrenar(Personaje.TipoEntrenamiento.FISICO);
                case 2 -> personaje.entrenar(Personaje.TipoEntrenamiento.DEFENSIVO);
                case 3 -> personaje.entrenar(Personaje.TipoEntrenamiento.ESPECIALIZADO);
                case 4 -> personaje.subirNivel();
                case 0 -> {
                    System.out.println("Entrenamiento cancelado");
                    return;
                }
                default -> {
                    System.out.println("Opción no válida");
                    return;
                }
            }

            if (repository.actualizar(personaje)) {
                System.out.println("\n¡Entrenamiento completado!");
                System.out.println("\n--- NUEVAS ESTADÍSTICAS ---");
                System.out.println(personaje.formatearFichaBase());
                System.out.println(personaje.getDetalleEstadisticas());
                System.out.println("Nuevo poder de combate: " + personaje.calcularPoderCombate());
            } else {
                System.out.println("No se pudieron guardar los cambios");
            }
        } catch (SQLException e) {
            System.out.println("Error durante el entrenamiento: " + e.getMessage());
        }
    }

    private void combatirPersonajes() {
        try {
            List<Personaje> personajes = repository.listarTodos();

            if (personajes.size() < 2) {
                System.out.println("Se necesitan al menos dos personajes para combatir");
                return;
            }

            System.out.println("\n===== SELECCIONAR COMBATIENTES =====");

            // Mostramos los personajes disponibles
            for (Personaje p : personajes) {
                System.out.println(p.formatearFichaBase());
            }

            int id1 = lector.leerEntero("\nID del primer personaje: ");
            int id2 = lector.leerEntero("ID del segundo personaje: ");

            if (id1 == id2) {
                System.out.println("Debes seleccionar dos personajes diferentes");
                return;
            }

            Personaje p1 = buscarPersonajePorId(personajes, id1);
            Personaje p2 = buscarPersonajePorId(personajes, id2);

            if (p1 == null || p2 == null) {
                System.out.println("No se encontró uno de los personajes seleccionados");
                return;
            }

            // No se permite combatir con personajes derrotados
            if (p1.getHpActual() == 0 || p2.getHpActual() == 0) {
                System.out.println("Uno de los personajes no tiene HP suficiente para combatir");
                System.out.println("Entrénalo defensivamente para recuperar HP");
                return;
            }

            SistemaCombate combate = new SistemaCombate();
            combate.iniciarCombate(p1, p2);
        } catch (SQLException e) {
            System.out.println("Error al consultar personajes: " + e.getMessage());
        }
    }

    // ===== OPCIÓN 6: EXPLORAR MAZMORRA =====
    private void explorarMazmorra() {
        try {
            List<Personaje> personajes = repository.listarTodos();

            if (personajes.isEmpty()) {
                System.out.println("No hay personajes registrados.");
                return;
            }

            System.out.println("\n--- ELIGE UN AVENTURERO ---");
            for (Personaje p : personajes) {
                System.out.println(p.formatearFichaBase());
            }

            int id = lector.leerEntero("\nID del personaje que explorará la mazmorra: ");
            Personaje personaje = buscarPersonajePorId(personajes, id);

            if (personaje == null) {
                System.out.println("No se encontró un personaje con ese ID.");
                return;
            }

            Mazmorra mazmorra = new Mazmorra();
            boolean victoria = mazmorra.explorar(personaje);

            if (victoria) {
                // Recompensa: sube de nivel y se guarda en la base de datos
                personaje.subirNivel();
                repository.actualizar(personaje);
                System.out.println("RECOMPENSA: ¡" + personaje.getNombre() + " sube al nivel " + personaje.getNivel() + "!");
                System.out.println(personaje.formatearFichaBase());
            } else {
                System.out.println("El aventurero fue rescatado. No obtuvo recompensa.");
            }
        } catch (SQLException e) {
            System.out.println("Error en la mazmorra: " + e.getMessage());
        }
    }


    // Busca un personaje por su ID
    private Personaje buscarPersonajePorId(List<Personaje> personajes, int id) {
        for (Personaje p : personajes) {
            if (p.getId() != null && p.getId().equals(id)) return p;
        }

        return null;
    }
}
