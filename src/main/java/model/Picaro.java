package model;

import java.math.BigDecimal;

public class Picaro extends Personaje implements Equipable {
    private int agilidad;
    private BigDecimal probCritico;
    private String dagaEquipada = "Daga de hierro";

    public Picaro(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                  int agilidad, BigDecimal probCritico) {
        super(id, nombre, TipoClase.PICARO, nivel, hpBase, atkBase, defBase);
        setAgilidad(agilidad);
        setProbCritico(probCritico);
    }

    @Override
    public int calcularPoderCombate() {
        double bonoCrit = probCritico.doubleValue() * 1.5;
        return (int) Math.round(getAtkBase() * 1.8 + agilidad * 2.5 + bonoCrit);
    }

    @Override
    public String describirAccionPrincipal() {
        return "Ataque furtivo con agilidad " + agilidad + " y " + probCritico + "% de crítico.";
    }

    @Override
    public String getDetalleEstadisticas() {
        return String.format("Agilidad: %d | Prob. Crítico: %.2f%% | Equipo: %s",
                agilidad, probCritico, dagaEquipada);
    }

    @Override
    public String getNombreTablaHija() {
        return "picaros";
    }

    @Override
    public boolean equiparObjeto(String nombreObjeto, int bonoAtaque, int bonoDefensa) {
        if (nombreObjeto == null || nombreObjeto.isBlank()) {
            return false;
        }
        this.dagaEquipada = nombreObjeto.trim();
        if (bonoAtaque > 0) {
            setAtkBase(getAtkBase() + bonoAtaque);
        }
        if (bonoDefensa > 0) {
            setDefBase(getDefBase() + bonoDefensa);
        }
        return true;
    }

    @Override
    public String obtenerResumenEquipo() {
        return "Daga actual: " + dagaEquipada;
    }

    @Override
    protected void mejorarAtributoEspecializado() {
        setAgilidad(getAgilidad() + 2);
    }

    // GETTERS
    public int getAgilidad() {
        return agilidad;
    }

    public BigDecimal getProbCritico() {
        return probCritico;
    }

    // SETTERS
    public void setAgilidad(int agilidad) {
        if (agilidad <= 0) {
            throw new IllegalArgumentException("La agilidad debe ser mayor que cero.");
        }
        this.agilidad = agilidad;
    }

    public void setProbCritico(BigDecimal probCritico) {
        if (probCritico == null || probCritico.compareTo(BigDecimal.ZERO) <= 0
                || probCritico.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("La probabilidad crítica debe ser mayor que 0 y hasta 100.");
        }
        this.probCritico = probCritico;
    }
}