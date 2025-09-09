package com.practicauno.practica_uno.Controllers;

// ----- Librerías de Spring ----
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// ----- Entidades o clases ----
import com.practicauno.practica_uno.Models.Entity.Producto;
import com.practicauno.practica_uno.Repository.productoRepository;
import com.practicauno.practica_uno.Service.GestionService;

// Anotaciones para definir el controlador y la ruta base
@Controller
@RequestMapping("/producto")

public class productoController {
    // Inyección de dependencias del repositorio
    @Autowired
    private productoRepository productoRepository;

    // Listar productos una vez esta en la ruta /producto
    @GetMapping()
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "productos"; // Carga el archivo productos.html
    }

    // FORMULARIO NUEVO CLIENTE
    @GetMapping("/nuevo")
    public String nuevoproducto(Model model) {
        // Siempre agregamos un producto vacío para evitar el error
        model.addAttribute("titulo", "Crear producto");
        model.addAttribute("producto", new Producto());
        return "formProducto";
    }

    // FORMULARIO EDITAR CLIENTE
    @GetMapping("/editar/{id}")
    public String editarproducto(@PathVariable("id") Long id, Model model) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("titulo", "Editar producto");
        model.addAttribute("producto", producto);
        return "formProducto";
    }

    // Guardar producto (tanto para nuevo como para editar)
     @Autowired
    private GestionService GestionService;

    @PostMapping
    public String guardarProducto(@ModelAttribute Producto producto, Model model) {
        try {
            GestionService.guardarProducto(producto);
            model.addAttribute("mensajeExito", "✅ Producto registrado correctamente.");
        } catch (Exception e) {
            model.addAttribute("mensajeError", e.getMessage());
            model.addAttribute("producto", producto);
            return "formProducto";
        }
        return "redirect:/producto";
    }

    // Eliminar producto
    @GetMapping("/eliminar/{id}")
    public String eliminarproducto(@PathVariable("id") Long id) {
        productoRepository.deleteById(id);
        return "redirect:/producto";
    }

}
