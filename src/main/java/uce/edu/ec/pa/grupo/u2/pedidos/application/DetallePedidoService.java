package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped
@Transactional 
public class DetallePedidoService {

     @Inject
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido) {
        this.detallePedidoRepository.create(detallePedido);
    }

    public Optional<DetallePedido> buscarPorId(Integer id) {
        return this.detallePedidoRepository.read(id);
    }

    public Optional<DetallePedido> buscarPorNombreProducto(String nombre) {
        return this.detallePedidoRepository.readByNombreProducto(nombre);
    }

     public List<DetallePedido> buscarTodoNative() {
        return this.detallePedidoRepository.readAllNative();
    }

     public Optional<DetallePedido> buscarPorNombreProductoNative(String nombre) {
        return this.detallePedidoRepository.readByNombreProductoNative(nombre);
    }

      public Optional<DetallePedido> buscarPorNombreProductoNamed(String nombre) {
        return this.detallePedidoRepository.readByNombreProductoNamed(nombre);
    }

    public Optional<DetallePedido> buscarPorCantidad(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidad(cantidad);
    }

    public Optional<DetallePedido> buscarPorNombreProductoNamedNative(String nombre) {
        return this.detallePedidoRepository.readByNombreProductoNamedNative(nombre);
    }

    public Optional<DetallePedido> buscarPorCantidadNamedNative(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNamedNative(cantidad);
    }

    public List<DetallePedido> buscarTodo() {
        return this.detallePedidoRepository.readAll();
    }

    public void actualizar(DetallePedido detallePedido) {
        this.detallePedidoRepository.update(detallePedido);
    }

    public void eliminar(Integer id) {
        this.detallePedidoRepository.delete(id);
    }
}
