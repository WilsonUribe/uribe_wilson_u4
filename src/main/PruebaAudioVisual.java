package main;
import java.util.Arrays;
import controlador.Control;
import media.*;
import repositorios.CSVContenido;
import repositorios.ExcepcionRep;
import vista.Consola;

public class PruebaAudioVisual {

    public static void main(String[] args) {
        // Repositorio
        CSVContenido repo = new CSVContenido("contenidos.csv");
        Consola view = new Consola();
        Control controller = new Control(repo, view);

        // Dependencias de abstracciones
        agregarPeliculas(controller);
        agregarSeries(controller);
        agregarDocumentales(controller);
        agregarOtros(controller);

        // Visualizador de la consola
        controller.mostrarTodos();

        // Salvado de Csv
        try {
            controller.guardarCsv();
            System.out.println("CSV creado: contenidos.csv");
        } catch (ExcepcionRep e) {
            System.err.println("Error al guardar CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void agregarPeliculas(Control c) {
        c.addPelicula("Face/off", 138, "Acción", "Paramount Pictures",
                Arrays.asList(
                        new Actor("Nicolas Cage", 61, "EE UU"),
                        new Actor("John Travolta", 71, "EE.UU.")
                ));
    }

    private static void agregarSeries(Control c) {
        Temporada t1 = new Temporada(1);
        t1.agregarEpisodio("Mosca");
        t1.agregarEpisodio("Ozymandias");
        c.addSerie("Breaking Bad", 60, "Drama", 5, Arrays.asList(t1));
    }

    private static void agregarDocumentales(Control c) {
        c.addDocumental("Cosmos", 45, "Science", "Astronomy", new Investigador("Carl Sagan", "Astrofísica", 30));
    }

    private static void agregarOtros(Control c) {
        c.addVideoMusical("Everytime We Touch", 3, "Eurodance", new Cantante("Natalie Holder", 44, "Alemania"));
        c.addCaricatura("Chowder", 11, "Comedia", new Creador("C. H Greenblatt", "Animación experimental", 40));
    }
}
