package media;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadasDeclaradas;
    private final List<Temporada> listaTemporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadasDeclaradas) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadasDeclaradas = Math.max(0, temporadasDeclaradas);
    }
    
    // Agrega temporada
    public void agregarTemporada(Temporada t) {
        if (t == null) return;
        // Evita el duplicado por número
        boolean existe = listaTemporadas.stream().anyMatch(x -> x.getNumero() == t.getNumero());
        if (!existe) listaTemporadas.add(t);
    }

    public List<Temporada> getListaTemporadas() { return Collections.unmodifiableList(listaTemporadas); }

    public int getTemporadasDeclaradas() { return temporadasDeclaradas; }
    public void setTemporadasDeclaradas(int v) { temporadasDeclaradas = Math.max(0, v); }
    
    // Metodo de datos
    @Override
    public String detalles() {
        String header = String.format("Serie: %s ID:%d", getTitulo(), getId());
        String basic = String.format("Género: %s  Duración promedio: %d minutos  Temporadas: %d",
                getGenero(), getDuracionEnMinutos(), temporadasDeclaradas);
        String temporadasText = listaTemporadas.isEmpty() ? "Temporadas: (ninguna cargada)"
                : "Temporadas:\n" + listaTemporadas.stream().map(t -> "  - " + t).collect(Collectors.joining("\n"));
        return String.join("\n", header, basic, temporadasText, "");
    }
    
    // Extension de Csv
    @Override
    public String toCsvRow() {
        String base = super.toCsvRow();
        String numeros = listaTemporadas.stream().map(t -> String.valueOf(t.getNumero())).collect(Collectors.joining(";"));
        return base + "," + temporadasDeclaradas + "," + escapeCsv(numeros);
    }

    public static String csvHeaders() {
        return ContenidoAudiovisual.csvHeaders() + ",temporadasDeclaradas,numerosTemporadas";
    }
}