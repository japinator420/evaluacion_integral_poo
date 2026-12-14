package service;

import model.Monstruo;
import model.Personaje;

import java.util.ArrayList;
import java.util.List;

/**
 * Controla la exploración de la mazmorra:
 * genera monstruos al azar y hace que el personaje pelee contra ellos sala por sala.
 */
public class Mazmorra {

    // Monstruos comunes que pueden aparecer en las salas 1 y 2
    private static final String[] NOMBRES = {"Goblin", "Esqueleto", "Lobo salvaje", "Orco"};

    // Cantidad de salas que tiene la mazmorra (la última es el jefe)
    private static final int TOTAL_SALAS = 3;

    // Crea la lista de monstruos que enfrentará el personaje
    private List<Monstruo> generarMonstruos(int nivel) {
        List<Monstruo> monstruos = new ArrayList<>();

        for (int sala = 1; sala < TOTAL_SALAS; sala++) {
            // Math.random() da un decimal entre 0 y 1; se convierte en una posición del arreglo
            int posicion = (int) (Math.random() * NOMBRES.length);
            String nombre = NOMBRES[posicion];

            // Los monstruos se hacen más fuertes según el nivel del personaje
            int hp = 30 + nivel * 10;
            int ataque = 8 + nivel * 2;
            int defensa = 4 + nivel;

            monstruos.add(new Monstruo(nombre, hp, ataque, defensa));
        }

        // Última sala: el jefe, con 50% más de vida y ataque
        int hpJefe = (int) Math.round((30 + nivel * 10) * 1.5);
        int ataqueJefe = (int) Math.round((8 + nivel * 2) * 1.5);
        monstruos.add(new Monstruo("Dragón (JEFE)", hpJefe, ataqueJefe, 6 + nivel));

        return monstruos;
    }

    // Recorre las salas. Devuelve true si el personaje vence a todos los monstruos.
    public boolean explorar(Personaje personaje) {
        System.out.println("\n===== " + personaje.getNombre().toUpperCase() + " ENTRA A LA MAZMORRA =====");

        List<Monstruo> monstruos = generarMonstruos(personaje.getNivel());
        int sala = 1;

        for (Monstruo monstruo : monstruos) {
            System.out.println("\n--- SALA " + sala + " de " + monstruos.size() + " ---");
            System.out.println("Aparece " + monstruo.getNombre()
                    + " (HP: " + monstruo.getHpMaximo()
                    + ", ATK: " + monstruo.getAtaque()
                    + ", Poder: " + monstruo.calcularPoderCombate() + ")");

            boolean gano = pelear(personaje, monstruo);
            if (!gano) {
                System.out.println("\n" + personaje.getNombre() + " fue derrotado en la sala " + sala + ".");
                return false;
            }

            System.out.println(personaje.getNombre() + " venció a " + monstruo.getNombre()
                    + ". HP restante: " + personaje.getHpActual() + "/" + personaje.getHpBase());
            sala++;
        }

        System.out.println("\n¡" + personaje.getNombre() + " conquistó la mazmorra!");
        return true;
    }

    // Combate por turnos entre el personaje y un monstruo
    private boolean pelear(Personaje personaje, Monstruo monstruo) {
        while (personaje.estaVivo() && monstruo.estaVivo()) {

            // Turno del personaje (polimorfismo: cada clase describe su propio ataque)
            int danioAlMonstruo = Math.max(1, personaje.getAtkBase() - monstruo.getDefensa() / 2);
            monstruo.recibirDanio(danioAlMonstruo);
            System.out.println("  " + personaje.describirAccionPrincipal()
                    + " -> " + danioAlMonstruo + " de daño");

            // Si el monstruo cayó, ya no contraataca
            if (!monstruo.estaVivo()) {
                break;
            }

            // Turno del monstruo (polimorfismo: el Guerrero reduce el daño con su armadura)
            int danioAlPersonaje = Math.max(1, monstruo.getAtaque() - personaje.getDefBase() / 2);
            personaje.recibirDanio(danioAlPersonaje);
            System.out.println("  " + monstruo.describirAccionPrincipal()
                    + " -> " + personaje.getNombre() + " queda con " + personaje.getHpActual() + " HP");
        }
        return personaje.estaVivo();
    }


}