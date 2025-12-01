package vista;
import java.util.List;
import media.ContenidoAudiovisual;

public interface VistaContenido {
    void mostrar(ContenidoAudiovisual contenido);
    void mostrarTodos(List<ContenidoAudiovisual> contenidos);
}
