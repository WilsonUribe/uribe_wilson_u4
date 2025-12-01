package repositorios;
import java.util.List;
import media.ContenidoAudiovisual;

// Abstracción de contenido
public interface RepositorioContenido {
    void saveAll(List<ContenidoAudiovisual> contenidos) throws ExcepcionRep;
}