package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pago;


public interface PagoRepository {

    // Created
    public void create(Pago pago);

    // Read por id
    public Optional<Pago> read(Integer id);

    public Optional<Pago> readByMetodoPago(String metodoPago);

    public List<Pago> readAll();

    public Optional<Pago> readByMetodoPagoNative(String metodoPago);

    public List<Pago> readAllNative();

    public Optional<Pago> readByMetodoPagoNamed(String metodoPago);

    public Optional<Pago> readByReferencia(String referencia);

     public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago);

    public Optional<Pago> readByReferenciaNamedNative(String referencia);

    // Update
    public void update(Pago pago);

    // Delete
    public void delete(Integer id);
}
