package com.universidad.productosweb.service;

import com.universidad.productosweb.model.Producto;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Capa de servicio que actúa como repositorio en memoria.
 * Spring gestiona esta instancia como singleton (@Service),
 * por lo que el Map persiste durante toda la vida de la aplicación.
 */
@Service
public class ProductoService {

    // Mapa ordenado: mantiene el orden de inserción
    private final Map<Long, Producto> productos = new LinkedHashMap<>();
    private Long contadorId = 1L;

    // Constructor: carga datos de ejemplo al iniciar la aplicación
    public ProductoService() {
        guardar(new Producto(null, "Laptop",  "Laptop 15 pulgadas 16 GB RAM", 1299.99));
        guardar(new Producto(null, "Mouse",   "Mouse inalámbrico ergonómico",    29.99));
        guardar(new Producto(null, "Teclado", "Teclado mecánico TKL",            89.99));
    }

    /** Retorna todos los productos como lista. */
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    /** Busca un producto por su ID; retorna Optional vacío si no existe. */
    public Optional<Producto> buscarPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }

    /**
     * Guarda un producto nuevo (asigna ID) o actualiza uno existente.
     * Si el ID es null se trata como creación; de lo contrario, como edición.
     */
    public Producto guardar(Producto producto) {
        if (producto.getId() == null) {
            producto.setId(contadorId++);
        }
        productos.put(producto.getId(), producto);
        return producto;
    }

    /** Elimina el producto con el ID indicado. */
    public void eliminar(Long id) {
        productos.remove(id);
    }
}
