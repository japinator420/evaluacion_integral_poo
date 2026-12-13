package model;

public class Clerigo extends Personaje {
    private int fe;
    private int poderCuracion;

    public Clerigo(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                   int fe, int poderCuracion) {
        super(id, nombre, TipoClase.CLERIGO, nivel, hpBase, atkBase, defBase);
        setFe(fe);
        setPoderCuracion(poderCuracion);
    }

    @Override
    public int calcularPoderCombate() {
        return getAtkBase() + getDefBase() + fe * 2 + poderCuracion * 3;
    }

    @Override
    public String describirAccionPrincipal() {
        return "Bendición y sanación con fe " + fe + " y poder de curación " + poderCuracion + ".";
    }

    @Override
    public String getDetalleEstadisticas() {
        return String.format("Fe: %d | Poder de Curación: %d", fe, poderCuracion);
    }

    @Override
    public String getNombreTablaHija() {
        return "clerigos";
    }

    @Override
    protected void mejorarAtributoEspecializado() {
        setFe(getFe() + 2);
    }

    // GETTERS
    public int getFe() {
        return fe;
    }

    public int getPoderCuracion() {
        return poderCuracion;
    }

    // SETTERS
    public void setFe(int fe) {
        if (fe <= 0) {
            throw new IllegalArgumentException("La fe debe ser mayor que cero.");
        }
        this.fe = fe;
    }

    public void setPoderCuracion(int poderCuracion) {
        if (poderCuracion <= 0) {
            throw new IllegalArgumentException("El poder de curación debe ser mayor que cero.");
        }
        this.poderCuracion = poderCuracion;
    }
}