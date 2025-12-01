package test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import media.*;

public class TestContenidoAudiovisual {

    @Test
    void testIdAutoIncremental() {
        Pelicula p1 = new Pelicula("Matrix", 130, "Acción", "Warner");
        Pelicula p2 = new Pelicula("Avatar", 160, "Sci-fi", "Fox");

        assertTrue(p2.getId() > p1.getId());
    }

    @Test
    void testGettersAndSetters() {
        Pelicula p = new Pelicula("Old Title", 100, "Drama", "Sony");

        p.setTitulo("New Title");
        p.setDuracionEnMinutos(120);
        p.setGenero("Acción");

        assertEquals("New Title", p.getTitulo());
        assertEquals(120, p.getDuracionEnMinutos());
        assertEquals("Acción", p.getGenero());
    }

    @Test
    void testDetallesPolimorfismo() {
        ContenidoAudiovisual c = new Pelicula(
                "Inception", 148, "Sci-fi", "Warner"
        );

        String details = c.detalles();

        assertTrue(details.contains("Inception"));
        assertTrue(details.contains("Sci-fi"));
    }

    @Test
    void testToCsvRow() {
        Pelicula p = new Pelicula("Interstellar", 169, "Sci-fi", "Paramount");

        String csv = p.toCsvRow();

        assertNotNull(csv);
        assertTrue(csv.contains("Interstellar"));
    }
}