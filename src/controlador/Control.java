package controlador;
import java.util.ArrayList;
import java.util.List;
import media.*;
import repositorios.*;
import vista.*;

// Controlador Central
public class Control {

    private final List<ContenidoAudiovisual> contenidos = new ArrayList<>();
    private final RepositorioContenido repository;
    private final vista.VistaContenido view;

    public Control(RepositorioContenido repository, VistaContenido view) {
        this.repository = repository;
        this.view = view;
    }

    // Metodos de creación
    public void addPelicula(String titulo, int duracion, String genero, String estudio, List<Actor> actores) {
        Pelicula p = new Pelicula(titulo, duracion, genero, estudio);
        if (actores != null) actores.forEach(p::agregarActor);
        contenidos.add(p);
    }

    public void addSerie(String titulo, int duracionPromedio, String genero, int temporadasDeclaradas, List<Temporada> temporadas) {
        SerieDeTV s = new SerieDeTV(titulo, duracionPromedio, genero, temporadasDeclaradas);
        if (temporadas != null) temporadas.forEach(s::agregarTemporada);
        contenidos.add(s);
    }

    public void addDocumental(String titulo, int duracion, String genero, String tema, Investigador investigador) {
        Documental d = new Documental(titulo, duracion, genero, tema);
        d.setInvestigador(investigador);
        contenidos.add(d);
    }

    public void addVideoMusical(String titulo, int duracion, String genero, Cantante cantante) {
        VideoMusical vm = new VideoMusical(titulo, duracion, genero, cantante);
        contenidos.add(vm);
    }

    public void addCaricatura(String titulo, int duracion, String genero, Creador creador) {
        Caricatura c = new Caricatura(titulo, duracion, genero, creador);
        contenidos.add(c);
    }

    public void mostrarTodos() {
        view.mostrarTodos(contenidos);
    }

    public void guardarCsv() throws ExcepcionRep {
        repository.saveAll(contenidos);
    }

    // Metodo de lista
    public List<ContenidoAudiovisual> getContenidos() {
        return new ArrayList<>(contenidos);
    }
}