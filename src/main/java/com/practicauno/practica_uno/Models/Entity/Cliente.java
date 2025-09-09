package com.practicauno.practica_uno.Models.Entity;

//----- Librerias de JAVA  ----
import java.io.Serializable;
import java.util.Date;

//----- Librerias de SPRING ----
import org.springframework.format.annotation.DateTimeFormat;

//----- Librerias de JPA ----
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

//--- Definir la clase como una entidad y mapearla a una tabla de la base de datos ----
@Entity
@Table(name = "cliente")

/*
 * Implementar Serializable para permitir la conversión de objetos a una
 * secuencia de bytes ----
 */
public class Cliente implements Serializable {
    // ----- Atributos de la clase ----
    // ----- Definir la clave primaria y su estrategia de generación ----
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;

    // ----- Mapeo de las columnas de la tabla ----
    private String Nombre;
    private String Apellido;
    private String Correo;

    // ----- Mapeo de la columna create_at y formato de fecha ----
    @Column(name = "create_at")
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date CreateAt;

    // Constructor vacío necesario para JPA
    public Cliente() {
    }

    // Constructor con parámetros
    public Cliente(Long iD, String nombre, String apellido, String correo, Date fecha) {
        ID = iD;
        Nombre = nombre;
        Apellido = apellido;
        Correo = correo;
        CreateAt = fecha;
    }

    // ----- Getters y Setters ----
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

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo) {
        Correo = correo;
    }

    public Date getCreateAt() {
        return CreateAt;
    }

    public void setCreateAt(Date createAt) {
        CreateAt = createAt;
    }

}
