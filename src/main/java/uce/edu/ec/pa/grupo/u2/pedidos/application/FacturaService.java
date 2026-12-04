package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped
@Transactional 
public class FacturaService {

     @Inject
    private FacturaRepository facturaRepository;

    public void guardar(Factura factura) {
        this.facturaRepository.create(factura);
    }

   public Optional<Factura> buscarPorId(Integer id) {
        return this.facturaRepository.read(id);
    }

    public Optional<Factura> buscarPorNumero(String numero) {
        return this.facturaRepository.readByNumber(numero);
    }

     public List<Factura> buscarTodoNative() {
        return this.facturaRepository.readAllNative();
    }

     public Optional<Factura> buscarPorNumeroNative(String numero) {
        return this.facturaRepository.readByNumberNative(numero);
    }

      public Optional<Factura> buscarPorNumeroNamed(String numero) {
        return this.facturaRepository.readByNumberNamed(numero);
    }

    public Optional<Factura> buscarPorFecha(LocalDate fecha) {
        return this.facturaRepository.readByFecha(fecha);
    }

     public Optional<Factura> buscarPorNumeroNamedNative(String numero) {
        return this.facturaRepository.readByNumberNamedNative(numero);
    }

    public Optional<Factura> buscarPorFechaNamedNative(LocalDate fecha) {
        return this.facturaRepository.readByFechaNamedNative(fecha);
    }

    public List<Factura> buscarTodo() {
        return this.facturaRepository.readAll();
    }

    public void actualizar(Factura factura) {
        this.facturaRepository.update(factura);
    }

    public void eliminar(Integer id) {
        this.facturaRepository.delete(id);
    }
}
