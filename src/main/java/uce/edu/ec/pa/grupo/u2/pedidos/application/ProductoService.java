package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Producto;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;

@ApplicationScoped
@Transactional //
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

   public Optional<Producto> buscarPorId(Integer id) {
        return this.productoRepository.read(id);
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByNombre(nombre);
    }

     public List<Producto> buscarTodoNative() {
        return this.productoRepository.readAllNative();
    }

     public Optional<Producto> buscarPorNombreNative(String nombre) {
        return this.productoRepository.readByNombreNative(nombre);
    }

      public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNombreNamed(nombre);
    }

    public Optional<Producto> buscarPorStock(Integer stock) {
        return this.productoRepository.readByStock(stock);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNombreNamedNative(nombre);
    }

    public Optional<Producto> buscarPorStockNamedNative(Integer stock) {
        return this.productoRepository.readByStockNamedNative(stock);
    }

    public List<Producto> buscarTodo() {
        return this.productoRepository.readAll();
    }
    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }
}
