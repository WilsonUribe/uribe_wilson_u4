package test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import controlador.Control;
import media.*;
import repositorios.CSVContenido;
import vista.Consola;
import java.util.List;

public class TestControl {

    @Test
    void testAgregarPelicula() {
        Control controller = new Control(
                new CSVContenido("controller_test.csv"),
                new Consola()
        );

        controller.addPelicula(
                "Face/off", 138, "Acción", "Paramount",
                List.of(new Actor("Nicolas Cage", 61, "EE.UU."))
        );

        assertDoesNotThrow(controller::mostrarTodos);
    }

    @Test
    void testAgregarDocumental() {
        Control controller = new Control(
                new CSVContenido("controller_test.csv"),
                new Consola()
        );

        Investigador inv = new Investigador("Carl Sagan", "Astrofísica", 30);

        controller.addDocumental("Cosmos", 45, "Science", "Universe", inv);

        assertDoesNotThrow(controller::mostrarTodos);
    }

    @Test
    void testGuardarCsvDesdeController() {
        Control controller = new Control(
                new CSVContenido("controller_test.csv"),
                new Consola()
        );

        controller.addVideoMusical("Song", 4, "Pop", new Cantante("Test", 20, "MX"));

        assertDoesNotThrow(() -> controller.guardarCsv());
    }
}