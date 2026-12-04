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

    public List<DetallePedido> readAll();

    // Update
    public void update(DetallePedido detallePedido);

    // Delete
    public void delete(Integer id);
}
