package com.practicauno.practica_uno.Models.DAO;

import java.util.List;

import com.practicauno.practica_uno.Models.Entity.Producto;

public interface IProductoDao {

    //----- Método que retorna toda la lista de Productos ----
    public List <Producto> findAll();

    //----- Método que retorna un producto por su ID ----
    public Producto findById(Long id);

    //----- Método que guarda un producto ----
    public Producto save(Producto producto);

    //----- Método que elimina un producto ----
    public void delete(Long id);


}
