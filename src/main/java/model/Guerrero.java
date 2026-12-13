package model;

public class Guerrero extends Personaje implements Equipable {
    private int fuerza;
    private int armadura;
    private String armaEquipada = "Espada oxidada";

    public Guerrero(Integer id, String nombre, int nivel, int hpBase, int atkBase, int defBase,
                    int fuerza, int armadura) {
        super(id, nombre, TipoClase.GUERRERO, nivel, hpBase, atkBase, defBase);
        setFuerza(fuerza);
        setArmadura(armadura);
    }

    @Override
    public int calcularPoderCombate() {
        return getAtkBase() * 2 + getDefBase() + fuerza * 3 + armadura * 2;
    }

    @Override
    public String describirAccionPrincipal() {
        return "Tajo contundente con fuerza " + fuerza + " y cobertura de armadura " + armadura + ".";
    }

    @Override
    public String getDetalleEstadisticas() {
        return String.format("Fuerza: %d | Armadura: %d | Equipo: %s", fuerza, armadura, armaEquipada);
    }

    @Override
    public String getNombreTablaHija() {
        return "guerreros";
    }

    @Override
    public boolean equiparObjeto(String nombreObjeto, int bonoAtaque, int bonoDefensa) {
        if (nombreObjeto == null || nombreObjeto.isBlank()) {
            return false;
        }
        this.armaEquipada = nombreObjeto.trim();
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
        return "Arma actual: " + armaEquipada;
    }

    //calcular el daño de un golpe poderoso
    public int golpePoderoso (){
        return getAtkBase() + getFuerza() * 2;
    }

    //reducir daño usando armadura
    @Override
    public void recibirDanio(int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException(" El daño debe ser mayor a cero. ");
        }
        int danioReal = Math.max(0, cantidad - armadura);
        setHpActual(Math.max(0, getHpActual() - danioReal));
    }

    @Override
    protected void mejorarAtributoEspecializado() {
        setFuerza(getFuerza() + 2);
    }

    // GETTERS
    public int getFuerza() {
        return fuerza;
    }

    public int getArmadura() {
        return armadura;
    }

    // SETTERS
    public void setFuerza(int fuerza) {
        if (fuerza <= 0) {
            throw new IllegalArgumentException("La fuerza debe ser mayor que cero.");
        }
        this.fuerza = fuerza;
    }

    public void setArmadura(int armadura) {
        if (armadura <= 0) {
            throw new IllegalArgumentException("La armadura debe ser mayor que cero.");
        }
        this.armadura = armadura;
    }
}

