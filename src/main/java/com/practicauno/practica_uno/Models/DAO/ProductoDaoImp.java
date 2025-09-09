package com.practicauno.practica_uno.Models.DAO;

//---- Librerías de Java ----
import java.util.List;

//---- Librerías de Spring ----
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

//---- Entidad Producto ----
import com.practicauno.practica_uno.Models.Entity.Producto;

//---- Librerías de JPA ----
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

//---- Implementación de la interfaz IProductoDao ----
//---- Anotación @Repository para indicar que es un componente de acceso a datos ----
@Repository
public class ProductoDaoImp implements IProductoDao{
    // ---- Inyección del EntityManager para interactuar con la base de datos ----
    
    @PersistenceContext // el de Jakarta, obtener un objeto del entity manager.
    private EntityManager em;

    // ---- Implementación de los métodos definidos en la interfaz IProductoDao ----
    // ---- Anotación @Transactional para gestionar las transacciones ----
    // ---- readOnly = true para indicar que es una operación de solo lectura ----
    @SuppressWarnings("unchecked")
    @Transactional(readOnly = true)

    //---- Consulta para obtener todos los productos ----
    @Override
    public List<Producto> findAll() {
        return em.createQuery("from Producto").getResultList();
    }

    //---- Consulta para obtener un producto por su ID ----
    @Override
    @Transactional(readOnly = true)
    public Producto findById(Long id) {
        return em.find(Producto.class, id);
    }

    //---- Método para guardar o actualizar un producto ----
    @Override
    @Transactional
    public Producto save(Producto producto) {
        return em.merge(producto);
    }

    //---- Método para eliminar un producto por su ID ----
    @Override
    @Transactional
    public void delete(Long id) {
        em.remove(findById(id));
    }

    
}
