package media;

public abstract class ContenidoAudiovisual {
    // Contador de Ids
    private static int contador = 1;
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    // Constructor 
    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = contador++;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public void setDuracionEnMinutos(int duracionEnMinutos) { this.duracionEnMinutos = duracionEnMinutos; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    // Método de detalle. 
    public abstract String detalles();

    // CSV y remplazo de campos.
    public String toCsvRow() {
        // Los campos comunes
        return String.format("%d,%s,%d,%s", id, escapeCsv(titulo), duracionEnMinutos, escapeCsv(genero));
    }

    // Cadena de Csv y expnasion de subclases
    public static String csvHeaders() {
        return "id,titulo,duracionEnMinutos,genero";
    }
    protected String escapeCsv(String s) {
        if (s == null) return "";
        // Escape de caracteres
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }
}