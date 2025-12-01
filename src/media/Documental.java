package media;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador investigador;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
    
    // Agrefar Investigador
    public void setInvestigador(Investigador investigador) { this.investigador = investigador; }
    public Investigador getInvestigador() { return investigador; }
    
    // Metodo de datos
    @Override
    public String detalles() {
        String header = String.format("Documental: %s ID:%d", getTitulo(), getId());
        String basic = String.format("Género: %s  Duración: %d minutos  Tema: %s", getGenero(), getDuracionEnMinutos(), tema);
        String invText = investigador == null ? "Investigador: (no asignado)" : "Investigador: " + investigador;
        return String.join("\n", header, basic, invText, "");
    }
    
    // Extension de Csv
    @Override
    public String toCsvRow() {
        String base = super.toCsvRow();
        String inv = investigador == null ? "" : investigador.getNombre();
        return base + "," + escapeCsv(tema) + "," + escapeCsv(inv);
    }

    public static String csvHeaders() {
        return ContenidoAudiovisual.csvHeaders() + ",tema,investigador";
    }
}