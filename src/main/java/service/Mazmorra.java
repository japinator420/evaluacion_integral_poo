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

}