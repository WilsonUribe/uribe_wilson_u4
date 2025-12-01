package media;

public class Creador {
    private final String nombre;
    private final String estilo;
    private final int añosExperiencia;

    public Creador(String nombre, String estilo, int añosExperiencia) {
        this.nombre = nombre;
        this.estilo = estilo;
        this.añosExperiencia = Math.max(0, añosExperiencia);
    }

    public String getNombre() { return nombre; }
    public String getEstilo() { return estilo; }
    public int getAñosExperiencia() { return añosExperiencia; }

    @Override
    public String toString() {
        return String.format("%s - Estilo: %s (%d años)", nombre, estilo, añosExperiencia);
    }
}