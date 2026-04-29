import com.daniel.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    @Test
    public void agregarProducto() {
        Producto p = new Producto("Papitas!", 4500.23, 4);
        //■ El precio de un producto es el que se pasó al constructor.
        assertEquals(4500.23, p.getPrecio());

        //■ Un producto con stock mayor a cero está disponible (estaDisponible() devuelve true).
        assertEquals(true, p.estaDisponible());

        //■ Un producto con stock igual a cero no está disponible.
        Producto p2 = new Producto("Doritos", 4500.23, 0);
        assertEquals(false, p2.estaDisponible());

        //■ Después de reducir el stock en una cantidad válida, el stock disminuye correctamente.
        p.reducirStock(4);

        assertEquals(0, p.getStock());

        //■ Intentar reducir el stock más de lo disponible lanza IllegalArgumentException.

        assertThrows(IllegalArgumentException.class, () -> p.reducirStock(1));

        //■ Crear un producto con precio negativo lanza IllegalArgumentException.
        assertThrows(IllegalArgumentException.class, () -> new Producto("Coca - Cola", -22.0, 2));
    }



}
