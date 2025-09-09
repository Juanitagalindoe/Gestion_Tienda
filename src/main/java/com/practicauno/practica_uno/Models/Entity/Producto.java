package com.practicauno.practica_uno.Models.Entity;

//--- Librerias  de JAVA ---
import java.io.Serializable;

//--- Librerias de JPA ---
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//-- Clase definida como una entidad y mapeada a una tabla de la base de datos ----
@Entity
@Table(name = "producto")

// -- Implementar Serializable para permitir la conversión de objetos a una
// secuencia de bytes ----
public class Producto implements Serializable {
    // --- Primary Key y su estrategia de generación ---
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;

    private String Nombre;
    private String Descripcion;
    private Long VlrUnit;
    private Long Stock;

    // --- Constructor con parámetros ---
    public Producto(Long iD, String nombre, String descripcion, Long vlrUnit, Long stock) {
        ID = iD;
        Nombre = nombre;
        Descripcion = descripcion;
        VlrUnit = vlrUnit;
        Stock = stock;
    }

    // --- Constructor vacío necesario para JPA ---
    public Producto() {
    }

    // --- Getters y Setters ---
    public Long getID() {
        return ID;
    }

    public void setID(Long iD) {
        ID = iD;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public Long getVlrUnit() {
        return VlrUnit;
    }

    public void setVlrUnit(Long vlrUnit) {
        VlrUnit = vlrUnit;
    }

    public Long getStock() {
        return Stock;
    }

    public void setStock(Long stock) {
        Stock = stock;
    }

}
