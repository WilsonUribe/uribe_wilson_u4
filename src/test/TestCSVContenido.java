package test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import media.*;
import repositorios.*;
import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class TestCSVContenido {

    @Test
    void testGuardarArchivoCsv() throws Exception {
        String path = "test_output.csv";
        CSVContenido repo = new CSVContenido(path);

        Pelicula p = new Pelicula("Matrix", 130, "Acción", "Warner");

        repo.saveAll(List.of(p));

        File f = new File(path);
        assertTrue(f.exists());

        String contenido = Files.readString(f.toPath());
        assertTrue(contenido.contains("Matrix"));
    }

    @Test
    void testExcepcionRutaInvalida() {
        CSVContenido repo =
                new CSVContenido("/ruta/que/no/existe/test.csv");

        Pelicula p = new Pelicula("Prueba", 111, "Test", "X");

        assertThrows(ExcepcionRep.class, () -> repo.saveAll(List.of(p)));
    }
}