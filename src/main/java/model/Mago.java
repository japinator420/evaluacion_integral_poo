package model;

public class Mago extends Personaje {
    private int manaMax;
    private int poderMagico;

    public Mago(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                int manaMax, int poderMagico) {
        super(id, nombre, TipoClase.MAGO, nivel, hpBase, atkBase, defBase);
        setManaMax(manaMax);
        setPoderMagico(poderMagico);
    }

    @Override
    public int calcularPoderCombate() {
        return getAtkBase() + poderMagico * 4 + (manaMax / 10);
    }

    @Override
    public String describirAccionPrincipal() {
        return "Lanza proyectil arcano con poder mágico " + poderMagico + " (MP máx: " + manaMax + ").";
    }

    @Override
    public String getDetalleEstadisticas() {
        return String.format("Maná Máx: %d | Poder Mágico: %d", manaMax, poderMagico);
    }

    @Override
    public String getNombreTablaHija() {
        return "magos";
    }

    @Override
    protected void mejorarAtributoEspecializado() {
        setPoderMagico(getPoderMagico() + 2);
    }

    // GETTERS
    public int getManaMax() {
        return manaMax;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    // SETTERS
    public void setManaMax(int manaMax) {
        if (manaMax <= 0) {
            throw new IllegalArgumentException("El maná máximo debe ser mayor que cero.");
        }
        this.manaMax = manaMax;
    }

    public void setPoderMagico(int poderMagico) {
        if (poderMagico <= 0) {
            throw new IllegalArgumentException("El poder mágico debe ser mayor que cero.");
        }
        this.poderMagico = poderMagico;
    }
}
