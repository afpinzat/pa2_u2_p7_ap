package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;

public interface DetallePedidoRepository {

    // Created
    public void create(DetallePedido detallePedido);

    // Read por id
    public Optional<DetallePedido> read(Integer id);

    public Optional<DetallePedido> readByNombreProducto(String nProducto);

    public Optional<DetallePedido> readByNombreProductoNative(String nProducto);

    public Optional<DetallePedido> readByNombreProductoNamed(String nProducto);

    public Optional<DetallePedido> readByCantidad(Integer cantidad);

    public Optional<DetallePedido> readByNombreProductoNamedNative(String nProducto);

    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad);

    public List<DetallePedido> readAll();

    public List<DetallePedido> readAllNative();

    // Update
    public void update(DetallePedido detallePedido);

    // Delete
    public void delete(Integer id);
}
