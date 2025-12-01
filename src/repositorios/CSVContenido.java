// Repositorio Csv
package repositorios;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import media.*;

public class CSVContenido implements RepositorioContenido {

    private final String path;

    public CSVContenido(String path) {
        this.path = path;
    }

    @Override
    public void saveAll(List<ContenidoAudiovisual> contenidos) throws ExcepcionRep {
        try (FileWriter fw = new FileWriter(path)) {
            writeHeader(fw);
            for (ContenidoAudiovisual c : contenidos) {
                fw.write(rowFor(c));
                fw.write(System.lineSeparator());
            }
            fw.flush();
        } catch (IOException e) {
            throw new ExcepcionRep("Error al escribir CSV", e);
        }
    }

    private void writeHeader(FileWriter fw) throws IOException {
    
        // Encabezado de ids
        fw.write("id,titulo,duracionEnMinutos,genero,extra1,extra2");
        fw.write(System.lineSeparator());
    }

    private String rowFor(ContenidoAudiovisual c) {
        if (c instanceof Pelicula) {
            Pelicula p = (Pelicula) c;
            return p.toCsvRow();
        } else if (c instanceof SerieDeTV) {
            SerieDeTV s = (SerieDeTV) c;
            return s.toCsvRow();
        } else if (c instanceof Documental) {
            Documental d = (Documental) c;
            return d.toCsvRow();
        } else if (c instanceof VideoMusical) {
            VideoMusical v = (VideoMusical) c;
            return v.toCsvRow();
        } else if (c instanceof Caricatura) {
            Caricatura car = (Caricatura) c;
            return car.toCsvRow();
        } else {
            return c.toCsvRow();
        }
    }
}
