package model;

public class Mago extends Personaje {
    private int manaMax;
    private int poderMagico;
    private int manaActual;

    public Mago(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                int manaMax, int poderMagico) {
        super(id, nombre, TipoClase.MAGO, nivel, hpBase, atkBase, defBase);
        setManaMax(manaMax);
        this.manaActual = manaMax;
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

    // Permite utilizar maná para lanzar hechizos
    public boolean gastarMana(int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero. ");
        }
        if (manaActual < cantidad){
            return false;
        }
        manaActual -= cantidad;
        return true;
    }

    //recuperar mana sin superar el maximo
    public void recuperarMana (int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException(" La recuperacion debe ser mayor a cero. ");
        }
        manaActual = Math.min(manaMax, manaActual + cantidad);
    }

    //lanza un hechizo que consume 10 puntos a mana
    public int lanzarHechizo(){
        if (!gastarMana(10)){
            throw new IllegalStateException(" No hay suficiente mana para lanzar hechizo. ");
        }
        return poderMagico * 2;
    }

    //obtiene el mana disponible
    public int getManaActual(){
        return manaActual;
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
