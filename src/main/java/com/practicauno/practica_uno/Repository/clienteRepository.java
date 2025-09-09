package com.practicauno.practica_uno.Repository;

// ---- Dependencias ----
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// ----- Clases o entidades ---------------
import com.practicauno.practica_uno.Models.Entity.Cliente;

//Repositorio para la entidad Cliente
@Repository

public interface clienteRepository extends JpaRepository<Cliente, Long> {

}
/*
 * JpaRepository<Entidad, Tipo de dato del ID>
 * Cliente es la entidad y Long es el tipo de dato del ID
 * Con esta interfaz podemos hacer operaciones CRUD en la tabla cliente
 * sin necesidad de implementar los métodos
 * Spring Data JPA se encarga de implementarlos automáticamente
 * Podemos agregar métodos personalizados si es necesario
 * por ejemplo, buscar clientes por nombre, etc.
 */
