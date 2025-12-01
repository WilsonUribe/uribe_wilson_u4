package media;

public class Cantante {
    private final String nombre;
    private final int edad;
    private final String nacionalidad;

    public Cantante(String nombre, int edad, String nacionalidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getNacionalidad() { return nacionalidad; }

    @Override
    public String toString() {
        return String.format("%s (%s, %d años)", nombre, nacionalidad, edad);
    }
}