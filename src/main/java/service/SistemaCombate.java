package service;

import model.Personaje;

public class SistemaCombate {

    // Controla los turnos de combate entre dos personajes
    public void iniciarCombate(Personaje p1, Personaje p2) {
        System.out.println("\n===== INICIO DEL COMBATE =====");
        System.out.println(p1.getNombre() + " VS " + p2.getNombre());

        System.out.println("\nEstado inicial: ");
        mostrarEstado(p1);
        mostrarEstado(p2);

        boolean turnoP1 = true;

        // El combate continúa mientras ambos personajes tengan HP

        while (p1.getHpActual() > 0 && p2.getHpActual() > 0) {
            if (turnoP1) {
                atacar(p1, p2);
            } else {
                atacar(p2, p1);
            }

            // Cambia al siguiente personaje
            turnoP1 = !turnoP1;
        }

        System.out.println("\n===== FIN DEL COMBATE =====");

        if (p1.getHpActual() > 0) {
            System.out.println("¡" + p1.getNombre() + " es el ganador!");
        } else {
            System.out.println("¡" + p2.getNombre() + " es el ganador!");
        }

        System.out.println("\nEstado final:");
        mostrarEstado(p1);
        mostrarEstado(p2);
    }

    // Ejecuta el ataque de un personaje
    private void atacar(Personaje atacante, Personaje defensor) {
        int danio = calcularDanio(atacante, defensor);

        System.out.println("\nTurno de " + atacante.getNombre());
        System.out.println(atacante.describirAccionPrincipal());

        int hpRestante = defensor.getHpActual() - danio;

        //Evita que el HP sea negativo
        if (hpRestante < 0) {
            hpRestante = 0;
        }

        defensor.setHpActual(hpRestante);

        System.out.println(defensor.getNombre() + " recibe " + danio + " de daño.");
        System.out.println("HP restante: " + defensor.getHpActual() + "/" + defensor.getHpBase());
    }

    // Calcula el daño considerando el ataque y la defensa
    private int calcularDanio(Personaje atacante, Personaje defensor) {
        int danio = atacante.getAtkBase() - (defensor.getDefBase() / 2);

        // El daño mínimo siempre es 1
        if (danio < 1) {
            danio = 1;
        }

        return danio;
    }

    // Muestra los HP actuales y máximos de un personaje
    private void mostrarEstado(Personaje personaje) {
        System.out.println(personaje.getNombre() + ": " + personaje.getHpActual() + "/" + personaje.getHpBase() + " HP");
    }
}
