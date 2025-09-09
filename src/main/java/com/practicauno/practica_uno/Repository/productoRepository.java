package com.practicauno.practica_uno.Repository;

// ---- Dependencias ----
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// ----- Clases o entidades ---------------
import com.practicauno.practica_uno.Models.Entity.Producto;

//----- Repositorio para la entidad Producto -----
@Repository
public interface productoRepository extends JpaRepository<Producto,Long> {
    
}
