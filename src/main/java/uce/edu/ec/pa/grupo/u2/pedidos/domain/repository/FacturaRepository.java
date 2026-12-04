package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.time.LocalDate;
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

    public Optional<Factura> readByNumberNamed(String numero);

    public Optional<Factura> readByFecha(LocalDate fecha);

    public Optional<Factura> readByNumberNamedNative(String numero);

    public Optional<Factura> readByFechaNamedNative(LocalDate fecha);



    // Update
    public void update(Factura factura);

    // Delete
    public void delete(Integer id);
}
