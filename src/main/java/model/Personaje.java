package model;

public abstract class Personaje implements Combateable {
    private Integer id;
    private String nombre;
    private TipoClase tipoClase;
    private int nivel;
    private int hpBase;
    private int atkBase;
    private int defBase;

    protected Personaje(Integer id, String nombre, TipoClase tipoClase,
                        int nivel, int hpBase, int atkBase, int defBase) {
        this.id = id;
        setNombre(nombre);
        this.tipoClase = tipoClase;
        setNivel(nivel);
        setHpBase(hpBase);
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

    // Metodo general de entrenamiento
    public void entrenar(TipoEntrenamiento tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de entrenamiento no puede ser nulo.");
        }

        switch (tipo) {
            case FISICO -> setAtkBase(getAtkBase() + 2);
            case DEFENSIVO -> setDefBase(getDefBase() + 2);
            case ESPECIALIZADO -> mejorarAtributoEspecializado();
        }
    }

    public abstract String getDetalleEstadisticas();
    public abstract String getNombreTablaHija();

    public void subirNivel() {
        this.nivel++;
        this.hpBase += 15;
        this.atkBase += 3;
        this.defBase += 2;
    }

    public String formatearFichaBase() {
        return String.format(
                "[#%s] %-14s | Clase: %-8s | Nv.%d | HP:%-4d ATK:%-3d DEF:%-3d",
                id == null ? "NEW" : id,
                nombre,
                tipoClase,
                nivel,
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
    public int getHpBase() { return hpBase; }
    public int getAtkBase() { return atkBase; }
    public int getDefBase() { return defBase; }

    // SETTERS -> Los atributos no pueden ser menores o iguales a cero.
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

    public void setHpBase(int hpBase) {
        if (hpBase <= 0) throw new IllegalArgumentException("HP debe ser mayor a 0.");
        this.hpBase = hpBase;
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

