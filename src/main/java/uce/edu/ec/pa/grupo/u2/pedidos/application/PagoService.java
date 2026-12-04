package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pago;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.PagoRepository;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> buscarPorId(Integer id) {
        return this.pagoRepository.read(id);
    }

    public Optional<Pago> buscarPorMetodoPago(String metodoPago) {
        return this.pagoRepository.readByMetodoPago(metodoPago);
    }

     public List<Pago> buscarTodoNative() {
        return this.pagoRepository.readAllNative();
    }

     public Optional<Pago> buscarPorMetodoPagoNative(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNative(metodoPago);
    }

      public Optional<Pago> buscarPorMetodoPagoNamed(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNamed(metodoPago);
    }

    public Optional<Pago> buscarPorReferencia(String referencia) {
        return this.pagoRepository.readByReferencia(referencia);
    }

      public Optional<Pago> buscarPorMetodoPagoNamedNative(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNamedNative(metodoPago);
    }

    public Optional<Pago> buscarPorReferenciaNamedNative(String referencia) {
        return this.pagoRepository.readByReferenciaNamedNative(referencia);
    }

    public List<Pago> buscarTodo() {
        return this.pagoRepository.readAll();
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Integer id) {
        this.pagoRepository.delete(id);
    }
}
