package model;

public class Arquero extends Personaje implements Equipable {
    private int precisionStat;
    private int alcance;
    private String arcoEquipado = "Arco corto";

    public Arquero(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                   int precisionStat, int alcance) {
        super(id, nombre, TipoClase.ARQUERO, nivel, hpBase, atkBase, defBase);
        setPrecisionStat(precisionStat);
        setAlcance(alcance);
    }

    @Override
    public int calcularPoderCombate() {
        return getAtkBase() * 2 + precisionStat * 2 + alcance;
    }

    @Override
    public String describirAccionPrincipal() {
        return "Disparo a distancia (" + alcance + " m) con precisión " + precisionStat + ".";
    }

    @Override
    public String getDetalleEstadisticas() {
        return String.format("Precisión: %d | Alcance: %d | Equipo: %s",
                precisionStat, alcance, arcoEquipado);
    }

    @Override
    public String getNombreTablaHija() {
        return "arqueros";
    }

    @Override
    public boolean equiparObjeto(String nombreObjeto, int bonoAtaque, int bonoDefensa) {
        if (nombreObjeto == null || nombreObjeto.isBlank()) {
            return false;
        }
        this.arcoEquipado = nombreObjeto.trim();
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
        return "Arco actual: " + arcoEquipado;
    }

    @Override
    protected void mejorarAtributoEspecializado() {
        setPrecisionStat(getPrecisionStat() + 2);
    }

    // GETTERS
    public int getPrecisionStat() {
        return precisionStat;
    }

    public int getAlcance() {
        return alcance;
    }

    // SETTERS
    public void setPrecisionStat(int precisionStat) {
        if (precisionStat <= 0) {
            throw new IllegalArgumentException("La precisión debe ser mayor que cero.");
        }
        this.precisionStat = precisionStat;
    }

    public void setAlcance(int alcance) {
        if (alcance <= 0) {
            throw new IllegalArgumentException("El alcance debe ser mayor que cero.");
        }
        this.alcance = alcance;
    }
}
