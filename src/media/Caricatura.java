package media;

public class Caricatura extends ContenidoAudiovisual {
    private Creador creador;

    public Caricatura(String titulo, int duracionEnMinutos, String genero, Creador creador) {
        super(titulo, duracionEnMinutos, genero);
        this.creador = creador;
    }
    
    // Agregar creador
    public Creador getCreador() { return creador; }
    public void setCreador(Creador creador) { this.creador = creador; }
    
    // Metodo de datos
    @Override
    public String detalles() {
        String header = String.format("Caricatura: %s ID:%d", getTitulo(), getId());
        String basic = String.format("Género: %s  Duración: %d minutos", getGenero(), getDuracionEnMinutos());
        String creadorTxt = creador == null ? "Creador: (no asignado)" : "Creador: " + creador;
        return String.join("\n", header, basic, creadorTxt, "");
    }
    
    // Extension de Csv
    @Override
    public String toCsvRow() {
        String base = super.toCsvRow();
        String creadorNombre = creador == null ? "" : creador.getNombre();
        return base + "," + escapeCsv(creadorNombre);
    }

    public static String csvHeaders() {
        return ContenidoAudiovisual.csvHeaders() + ",creador";
    }
}