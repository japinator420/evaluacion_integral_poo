package model;

/**
 * Representa a un enemigo de la mazmorra.
 * No es un Personaje (no se guarda en la BD), pero implementa la misma
 * interfaz Combateable, por eso también sabe calcular su poder y describir su ataque.
 */
public class Monstruo implements Combateable {
    // Atributos privados (encapsulamiento)
    private String nombre;
    private int hpMaximo;
    private int hpActual;
    private int ataque;
    private int defensa;

    // Constructor
    public Monstruo(String nombre, int hpMaximo, int ataque, int defensa) {
        this.nombre = nombre;
        this.hpMaximo = hpMaximo;
        this.hpActual = hpMaximo;   // el monstruo empieza con la vida llena
        this.ataque = ataque;
        this.defensa = defensa;
    }

    // Resta vida sin bajar de 0
    public void recibirDanio(int cantidad) {
        hpActual = Math.max(0, hpActual - cantidad);
    }

    // El monstruo sigue en pie mientras tenga vida
    public boolean estaVivo() {
        return hpActual > 0;
    }

    // Métodos de la interfaz Combateable
    @Override
    public int calcularPoderCombate() {
        return ataque * 2 + defensa + hpMaximo / 10;
    }

    @Override
    public String describirAccionPrincipal() {
        return "¡" + nombre + " ataca ferozmente!";
    }

    // GETTERS
    public String getNombre() { return nombre; }
    public int getHpMaximo() { return hpMaximo; }
    public int getHpActual() { return hpActual; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
}