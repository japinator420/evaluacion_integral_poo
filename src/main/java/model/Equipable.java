package model;

public interface Equipable {
    boolean equiparObjeto(String nombreObjeto, int bonoAtaque, int bonoDefensa);
    String obtenerResumenEquipo();
}
