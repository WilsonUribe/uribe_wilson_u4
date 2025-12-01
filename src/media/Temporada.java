package media;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Temporada {
    private final int numero;
    private final List<String> episodios = new ArrayList<>();

    public Temporada(int numero) {
        if (numero < 1) throw new IllegalArgumentException("Número de temporada debe ser >= 1");
        this.numero = numero;
    }

    public int getNumero() { return numero; }

    public void agregarEpisodio(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) throw new IllegalArgumentException("Título inválido");
        episodios.add(titulo);
    }

    public List<String> getEpisodios() {
        return Collections.unmodifiableList(episodios);
    }

    @Override
    public String toString() {
        return String.format("Temporada %d (%d episodios)", numero, episodios.size());
    }
}