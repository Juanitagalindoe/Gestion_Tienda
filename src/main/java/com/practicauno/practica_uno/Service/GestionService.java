package com.practicauno.practica_uno.Service;

// Importaciones necesarias
import com.practicauno.practica_uno.Models.Entity.Cliente;
import com.practicauno.practica_uno.Models.Entity.Producto;
import com.practicauno.practica_uno.Repository.clienteRepository;
import com.practicauno.practica_uno.Repository.productoRepository;

// ----- librerías de Spring Boot-----
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

// ----- Clase de servicio para gestionar clientes y productos -----
@Service
public class GestionService {

    // Repositorios y JdbcTemplate inyectados
    @Autowired
    private clienteRepository clienteRepository;

    @Autowired
    private productoRepository productoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Ajustar secuencia automáticamente para cliente
    private void ajustarSecuenciaCliente() {
        Long ultimoId = jdbcTemplate.queryForObject("SELECT MAX(ID) FROM cliente", Long.class);
        long nuevoInicio = (ultimoId == null) ? 1 : ultimoId + 1;
        jdbcTemplate.execute("ALTER TABLE cliente ALTER COLUMN id RESTART WITH " + nuevoInicio);
    }

    // Ajustar secuencia automáticamente para producto
    private void ajustarSecuenciaProducto() {
        Long ultimoId = jdbcTemplate.queryForObject("SELECT MAX(ID) FROM producto", Long.class);
        long nuevoInicio = (ultimoId == null) ? 1 : ultimoId + 1;
        jdbcTemplate.execute("ALTER TABLE producto ALTER COLUMN id RESTART WITH " + nuevoInicio);
    }

    // Guardar cliente con validación
    public Cliente guardarCliente(Cliente cliente) throws Exception {
        ajustarSecuenciaCliente();
        return clienteRepository.save(cliente);
    }

    // Guardar producto con validación
    public Producto guardarProducto(Producto producto) throws Exception {
        ajustarSecuenciaProducto();
        return productoRepository.save(producto);
    }
}
