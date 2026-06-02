package com.universidad.productosweb.controller;

import com.universidad.productosweb.model.Producto;
import com.universidad.productosweb.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador MVC que gestiona todas las rutas bajo /productos.
 * Implementa el patrón Post/Redirect/Get (PRG) para evitar
 * el reenvío accidental de formularios al presionar F5.
 */
@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService servicio;

    // ── GET /productos ────────────────────────────────────────────────────
    /** Lista todos los productos registrados. */
    @GetMapping
    public String listar(Model model,
                         @RequestParam(required = false) String mensaje) {
        model.addAttribute("productos", servicio.obtenerTodos());
        if (mensaje != null) model.addAttribute("mensaje", mensaje);
        return "productos/lista";
    }

    // ── GET /productos/nuevo ──────────────────────────────────────────────
    /** Muestra el formulario vacío para crear un nuevo producto. */
    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("accion", "Crear");
        return "productos/formulario";
    }

    // ── GET /productos/editar/{id} ────────────────────────────────────────
    /** Muestra el formulario prellenado con los datos del producto a editar. */
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Producto producto = servicio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
        model.addAttribute("producto", producto);
        model.addAttribute("accion", "Editar");
        return "productos/formulario";
    }

    // ── POST /productos/guardar ───────────────────────────────────────────
    /**
     * Recibe el formulario (crear o editar), persiste el producto
     * y redirige al listado (patrón PRG).
     */
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto,
                          RedirectAttributes redirectAttrs) {
        boolean esNuevo = (producto.getId() == null || producto.getId() == 0);
        servicio.guardar(producto);
        redirectAttrs.addAttribute("mensaje",
                esNuevo ? "Producto creado exitosamente"
                        : "Producto actualizado exitosamente");
        return "redirect:/productos";
    }

    // ── GET /productos/eliminar/{id} ──────────────────────────────────────
    /** Elimina el producto indicado y redirige al listado (patrón PRG). */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id,
                           RedirectAttributes redirectAttrs) {
        servicio.eliminar(id);
        redirectAttrs.addAttribute("mensaje", "Producto eliminado exitosamente");
        return "redirect:/productos";
    }
}
