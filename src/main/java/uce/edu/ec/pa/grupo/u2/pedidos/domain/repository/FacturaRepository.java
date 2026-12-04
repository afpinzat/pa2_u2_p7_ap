package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    // Created
    public void create(Factura factura);

    // Read por id
    public Optional<Factura> read(Integer id);

    public Optional<Factura> readByNumber(String numero);

    public List<Factura> readAll();


    public Optional<Factura> readByNumberNative(String numero);

    public List<Factura> readAllNative();



    // Update
    public void update(Factura factura);

    // Delete
    public void delete(Integer id);
}
