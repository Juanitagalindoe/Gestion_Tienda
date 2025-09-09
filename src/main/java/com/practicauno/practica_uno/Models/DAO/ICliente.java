package com.practicauno.practica_uno.Models.DAO;

import java.util.List;

import com.practicauno.practica_uno.Models.Entity.Cliente;

//-- Clase donde se almacena la definición de los métodos -----
public interface ICliente {
    //----- Método que retorna toda la lista de usuarios ----
    public List <Cliente> findAll();

    //----- Método que retorna un usuario por su ID ----
    public Cliente findById(Long id);

    //----- Método que guarda un usuario ----
    public Cliente save(Cliente cliente);

    //----- Método que elimina un usuario ----
    public void delete(Long id);

}
