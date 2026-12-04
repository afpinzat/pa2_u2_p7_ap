package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    // Created
    public void create(Producto producto);

    // Read por id
    public Optional<Producto> read(Integer id);

    public Optional<Producto> readByNombre(String nombre);

    public List<Producto> readAll();

    public Optional<Producto> readByNombreNative(String nombre);

    public List<Producto> readAllNative();

    public Optional<Producto> readByNombreNamed(String nombre);

    public Optional<Producto> readByStock(Integer stock);

     public Optional<Producto> readByNombreNamedNative(String nombre);

    public Optional<Producto> readByStockNamedNative(Integer stock);

    // Update
    public void update(Producto producto);

    // Delete
    public void delete(Integer id);

}
