package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pago;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.PagoRepository;

@ApplicationScoped 
public class PagoRepositoryImpl implements PagoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
       this.entityManager.persist(pago); //hace el insert
    }

    @Override
    public Optional<Pago> read(Integer id) {
        Pago pago = this.entityManager.find(Pago.class, id);
        return Optional.ofNullable(pago);
    }

    

    @Override
    public List<Pago> readAll() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Pago> readByMetodoPago(String metodoPago) {
        TypedQuery<Pago> query = this.entityManager.createQuery(
                "SELECT p FROM Pago p WHERE p.metodoPago = :mPagoVariable",
                Pago.class);
        query.setParameter("mPagoVariable", metodoPago);
        return query.getResultStream().findFirst();
    }


    @Override
    public void update(Pago pago) {
        // TODO Auto-generated method stub
        this.entityManager.merge(pago);
    }

   @Override
    public void delete(Integer id) {
        Optional<Pago> pago = this.read(id);
        pago.ifPresent(this.entityManager::remove);
    }
}
