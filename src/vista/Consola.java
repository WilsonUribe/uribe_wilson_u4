package vista;
import java.util.List;
import media.ContenidoAudiovisual;

public class Consola implements VistaContenido {

    @Override
    public void mostrar(ContenidoAudiovisual contenido) {
        // delegamos a modelo que construye su detalle (SRP)
        System.out.println(contenido.detalles());
    }

    @Override
    public void mostrarTodos(List<ContenidoAudiovisual> contenidos) {
        contenidos.forEach(this::mostrar);
    }
}
