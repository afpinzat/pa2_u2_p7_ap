package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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
    public Optional<Pago> readByMetodoPagoNative(String metodoPago) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos p WHERE p.pago_metodo = :mPagoVariable",
                Pago.class);

        myQuery.setParameter("mPagoVariable", metodoPago);
        Pago pago = (Pago) myQuery.getSingleResult();
        return Optional.ofNullable(pago);
    }

    @Override
    public List<Pago> readAllNative() {

          Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos",
                Pago.class);

        return myQuery.getResultList();
    }

        @Override
    public Optional<Pago> readByMetodoPagoNamed(String metodoPago) {
        TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorMetodoPago", Pago.class);
        myQuery.setParameter("metodoPago", metodoPago);
        Pago pago = null;

        if(!myQuery.getResultList().isEmpty()){
            pago = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(pago);
        
    }

    @Override
    public Optional<Pago> readByReferencia(String referencia) {
        TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorReferencia", Pago.class);
        myQuery.setParameter("referencia", referencia);
        Pago pago = null;

        if(!myQuery.getResultList().isEmpty()){
            pago = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago) {
         TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorMetodoPagoNamedNative", Pago.class);
        myQuery.setParameter("metodoPago", metodoPago);

        Pago pago = null;

        if(!myQuery.getResultList().isEmpty()){
            pago = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByReferenciaNamedNative(String referencia) {
        // TODO Auto-generated method stub
        TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorReferenciaNamedNative", Pago.class);
        myQuery.setParameter("referencia", referencia);

        Pago pago = null;

        if(!myQuery.getResultList().isEmpty()){
            pago = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(pago);
        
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
