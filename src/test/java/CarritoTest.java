import com.daniel.Carrito;
import com.daniel.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CarritoTest {

    //■ Un carrito recién creado está vacío.
    @Test
    void crearCarrito() {
        Carrito carrito = new Carrito();
        assertTrue(carrito.estaVacio());
    }

    //■ Después de agregar un producto, la cantidad de productos es 1.
    @Test
    void crearProducto() {
        Producto p = new Producto("Papitas", 5000.23, 6);
        Carrito carrito = new Carrito();
        carrito.agregar(p);
        assertEquals(1, carrito.cantidadDeProductos());
    }

    //■ El total de un carrito con dos productos es la suma de sus precios.
    @Test
    void sumaDeProductos() {
        Producto p = new Producto("Papitas", 5000.23, 6);
        Producto p2 = new Producto("gaseosa", 3500.42, 20);

        Carrito carrito = new Carrito();
        carrito.agregar(p);
        carrito.agregar(p2);
        assertEquals(8500.65, carrito.calcularTotal());
    }

    //■ Un carrito con al menos un producto no está vacío.
    @Test
    void carritoConProductoIsVacio() {
        Producto p = new Producto("Papitas", 5000.23, 6);
        Carrito carrito = new Carrito();

        carrito.agregar(p);
        assertFalse(carrito.estaVacio());
    }

    //■ El total de un carrito vacío es 0.
    @Test
    void calcularTotalCarritoVacio() {
        Carrito carrito = new Carrito();
        assertEquals(0, carrito.calcularTotal());
    }

    //Tarea 3 prueba libre: Envio gratis?
    @Test
    void envioGratis() {
        Producto p = new Producto("Papitas", 5000.0, 6);
        Producto p2 = new Producto("gaseosa", 4000.0, 20);

        Carrito carrito = new Carrito();
        carrito.agregar(p);
        carrito.agregar(p2);
        carrito.agregar(p);

        //Asercion para validar si se puede hacer un envio gratis que debe recibir true
        assertTrue(carrito.envioGratis());
    }

}
