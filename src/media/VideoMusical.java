package media;

public class VideoMusical extends ContenidoAudiovisual {
    private Cantante cantante;

    public VideoMusical(String titulo, int duracionEnMinutos, String genero, Cantante cantante) {
        super(titulo, duracionEnMinutos, genero);
        this.cantante = cantante;
    }
    
    // Agregar cantante
    public Cantante getCantante() { return cantante; }
    public void setCantante(Cantante cantante) { this.cantante = cantante; }
    
    // Metodo de datos
    @Override
    public String detalles() {
        String header = String.format("Video Musical: %s ID:%d", getTitulo(), getId());
        String basic = String.format("Género: %s  Duración: %d minutos", getGenero(), getDuracionEnMinutos());
        String cantanteTxt = cantante == null ? "Cantante: (no asignado)" : "Cantante: " + cantante;
        return String.join("\n", header, basic, cantanteTxt, "");
    }
    
    // Extension Csv
    @Override
    public String toCsvRow() {
        String base = super.toCsvRow();
        String cantanteNombre = cantante == null ? "" : cantante.getNombre();
        return base + "," + escapeCsv(cantanteNombre);
    }

    public static String csvHeaders() {
        return ContenidoAudiovisual.csvHeaders() + ",cantante";
    }
}