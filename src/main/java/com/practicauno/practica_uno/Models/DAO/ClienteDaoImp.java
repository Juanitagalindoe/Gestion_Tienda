package com.practicauno.practica_uno.Models.DAO;

//---- Librerías de Java
import java.util.List;

//---- Librerías de Spring
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

//---- Entidad Cliente ----
import com.practicauno.practica_uno.Models.Entity.Cliente;

//---- Librerías de JPA
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

//---- Implementación de la interfaz ICliente ----
//---- Anotación @Repository para indicar que es un componente de acceso a datos ----
@Repository
public class ClienteDaoImp implements ICliente {
    // ---- Inyección del EntityManager para interactuar con la base de datos ----
    @PersistenceContext // el de Jakarta, obtener un objeto del entity manager.
    private EntityManager em;

    // ---- Implementación de los métodos definidos en la interfaz ICliente ----
    // ---- Anotación @Transactional para gestionar las transacciones ----
    // ---- readOnly = true para indicar que es una operación de solo lectura ----
    @SuppressWarnings("unchecked")
    @Transactional(readOnly = true)

    //---- Consulta para obtener todos los clientes ----
    @Override
    public List<Cliente> findAll() {
        return em.createQuery("from Usuario").getResultList();
    }

    //---- Consulta para obtener un cliente por su ID ----
    @Override
    @Transactional
    public Cliente findById(Long id) {
        return em.find(Cliente.class, id);
    }

    //---- Método para guardar o actualizar un cliente ----
    @Override
    @Transactional
    public Cliente save(Cliente cliente) {
        return em.merge(cliente);
    }

    //---- Método para eliminar un cliente por su ID ----
    @Override
    @Transactional
    public void delete(Long id) {
        Cliente cliente = findById(id);
        if (cliente != null) {
            em.remove(cliente);
        }
    }

}
