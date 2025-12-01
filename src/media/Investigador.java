package media;

public class Investigador {
    private final String nombre;
    private final String especialidad;
    private final int añosExperiencia;

    public Investigador(String nombre, String especialidad, int añosExperiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.añosExperiencia = Math.max(0, añosExperiencia);
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public int getAñosExperiencia() { return añosExperiencia; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d años)", nombre, especialidad, añosExperiencia);
    }
}