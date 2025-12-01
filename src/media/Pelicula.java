package media;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private final List<Actor> actores = new ArrayList<>();
    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    // Agregar Actores
    public void agregarActor(Actor actor) {
        if (actor == null) return;
        actores.add(actor);
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    public String getEstudio() { return estudio; }
    public void setEstudio(String estudio) { this.estudio = estudio; }

    @Override
    public String detalles() {
        // Metodo de datos
        String header = String.format("Película: %s ID:%d", getTitulo(), getId());
        String basic = String.format("Género: %s  Duración: %d minutos  Estudio: %s",
                getGenero(), getDuracionEnMinutos(), estudio);
        String actoresText = actores.isEmpty() ? "Actores: (no hay actores añadidos)"
                : "Actores:\n" + actores.stream().map(a -> "  - " + a).collect(Collectors.joining("\n"));
        return String.join("\n", header, basic, actoresText, "");
    }
    
    // Extension del Csv
    @Override
    public String toCsvRow() {
        String base = super.toCsvRow();
        String actoresConc = actores.stream().map(Actor::getNombre).collect(Collectors.joining(";"));
        return base + "," + escapeCsv(estudio) + "," + escapeCsv(actoresConc);
    }

    public static String csvHeaders() {
        return ContenidoAudiovisual.csvHeaders() + ",estudio,actores";
    }
}