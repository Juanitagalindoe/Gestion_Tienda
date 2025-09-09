package com.practicauno.practica_uno.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.practicauno.practica_uno.Models.Entity.Cliente;
import com.practicauno.practica_uno.Repository.clienteRepository;
import com.practicauno.practica_uno.Service.GestionService;

@Controller
@RequestMapping("/cliente")
public class clienteController {

    @Autowired
    private clienteRepository clienteRepository;

    // Listar clientes
    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("titulo", "Listado de Clientes");
        model.addAttribute("clientes", clienteRepository.findAll());
        return "clientes";
    }

    // FORMULARIO NUEVO CLIENTE
    @GetMapping("/nuevo")
    public String nuevoCliente(Model model) {
        // Siempre agregamos un cliente vacío para evitar el error
        model.addAttribute("titulo", "Crear Cliente");
        model.addAttribute("cliente", new Cliente());
        return "formCliente";
    }

    // FORMULARIO EDITAR CLIENTE
    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable("id") Long id, Model model) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("titulo", "Editar Cliente");
        model.addAttribute("cliente", cliente);
        return "formCliente";
    }

    @Autowired
    private GestionService GestionService;

    // Guardar cliente (nuevo o editado)
    @PostMapping
    public String guardarcliente(@ModelAttribute Cliente cliente, Model model) {
        try {
            GestionService.guardarCliente(cliente);
            model.addAttribute("mensajeExito", "✅ cliente registrado correctamente.");
        } catch (Exception e) {
            model.addAttribute("mensajeError", e.getMessage());
            model.addAttribute("cliente", cliente);
            return "formcliente";
        }
        return "redirect:/cliente";
    }

    // Eliminar cliente
    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") Long id) {
        clienteRepository.deleteById(id);
        return "redirect:/cliente";
    }
}
