package com.miempresa.entidad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void testGetNombre() {
        Producto producto = new Producto("Libro", 25.0);
        assertEquals("Libro", producto.getNombre());
    }

    @Test
    void testGetPrecio() {
        Producto producto = new Producto("Libro", 25.0);
        assertEquals(25.0, producto.getPrecio());
    }

    @Test
    void testSetNombre() {
        Producto producto = new Producto("Libro", 25.0);
        producto.setNombre("Cuaderno");
        assertEquals("Cuaderno", producto.getNombre());
    }

    @Test
    void testSetPrecio() {
        Producto producto = new Producto("Libro", 25.0);
        producto.setPrecio(30.0);
        assertEquals(30.0, producto.getPrecio());
    }

    @Test
    void testSetPrecioNegativo() {
        Producto producto = new Producto("Libro", 25.0);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> producto.setPrecio(-5)
        );

        assertTrue(exception.getMessage().contains("El precio no puede ser negativo"));
    }
}