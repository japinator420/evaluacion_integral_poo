
package model;

public abstract class Personaje implements Combateable {
    private Integer id;
    private String nombre;
    private TipoClase tipoClase;
    private int nivel;
    private int hpBase;
    private int hpActual;
    private int atkBase;
    private int defBase;

    protected Personaje(Integer id, String nombre, TipoClase tipoClase,
                        int nivel, int hpBase, int atkBase, int defBase) {
        this.id = id;
        setNombre(nombre);
        this.tipoClase = tipoClase;
        setNivel(nivel);
        setHpBase(hpBase);
        this.hpActual = hpBase;
        setAtkBase(atkBase);
        setDefBase(defBase);
    }

    public enum TipoClase {
        GUERRERO, MAGO, PICARO, ARQUERO, CLERIGO
    }

    public enum TipoEntrenamiento {
        FISICO,
        DEFENSIVO,
        ESPECIALIZADO
    }

    protected abstract void mejorarAtributoEspecializado();

    // Aplica las mejoras correspondientes al tipo de entrenamiento
    public void entrenar(TipoEntrenamiento tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de entrenamiento no puede ser nulo.");
        }

        switch (tipo) {
            case FISICO -> setAtkBase(getAtkBase() + 2);
            case DEFENSIVO -> {
                setDefBase(getDefBase() + 2);
                recuperarHp(10);
            }
            case ESPECIALIZADO -> mejorarAtributoEspecializado();
        }
    }

    // Recupera HP sin superar el HP máximo
    public void recuperarHp(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La recuperación debe ser mayor que cero.");
        }

        hpActual += cantidad;

        if (hpActual > hpBase) {
            hpActual = hpBase;
        }
    }
    //Reduce los puntos de vida del personaje al recibir el daño
    public void recibirDanio(int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException(" El daño debe ser mayor a cero. ");
        }
        hpActual = Math.max(0, hpActual - cantidad);
    }

    //Comprueba si el personja todavia tiene puntos de vida
    public boolean estaVivo (){
        return hpActual > 0;
    }

    // Sube de nivel y aumenta las estadísticas principales
    public void subirNivel() {
        nivel++;
        hpBase += 15;
        hpActual += 15;

        atkBase += 3;
        defBase += 2;
    }

    public abstract String getDetalleEstadisticas();
    public abstract String getNombreTablaHija();

    public String formatearFichaBase() {
        return String.format(
                "[#%s] %-14s | Clase: %-8s | Nv.%d | HP:%d/%-4d ATK:%-3d DEF:%-3d",
                id == null ? "NEW" : id,
                nombre,
                tipoClase,
                nivel,
                hpActual,
                hpBase,
                atkBase,
                defBase
        );
    }

    // GETTERS
    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoClase getTipoClase() { return tipoClase; }
    public int getNivel() { return nivel; }

    // HP máximo
    public int getHpBase() { return hpBase; }

    // HP disponible actualmente
    public int getHpActual() { return hpActual; }

    public int getAtkBase() { return atkBase; }
    public int getDefBase() { return defBase; }

    // SETTERS
    public void setId(Integer id) { this.id = id; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setNivel(int nivel) {
        if (nivel < 1) {
            throw new IllegalArgumentException("El nivel debe ser mayor o igual a 1.");
        }
        this.nivel = nivel;
    }

    // Modifica el HP máximo y ajusta el HP actual si fuera necesario
    public void setHpBase(int hpBase) {
        if (hpBase <= 0) throw new IllegalArgumentException("HP debe ser mayor a 0.");
        this.hpBase = hpBase;

        if (hpActual > hpBase) {
            hpActual = hpBase;
        }
    }

    // Permite que el HP actual llegue a cero durante un combate
    public void setHpActual(int hpActual) {
        if (hpActual < 0 || hpActual > hpBase) {
            throw new IllegalArgumentException("El HP actual debe estar entre 0 y el HP máximo.");
        }

        this.hpActual = hpActual;
    }

    public void setAtkBase(int atkBase) {
        if (atkBase <= 0) throw new IllegalArgumentException("ATK debe ser mayor a 0.");
        this.atkBase = atkBase;
    }

    public void setDefBase(int defBase) {
        if (defBase <= 0) throw new IllegalArgumentException("DEF debe ser mayor a 0.");
        this.defBase = defBase;
    }
}

