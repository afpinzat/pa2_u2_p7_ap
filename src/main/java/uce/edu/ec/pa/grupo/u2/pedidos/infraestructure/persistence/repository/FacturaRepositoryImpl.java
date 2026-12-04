package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura); // hace el insert
    }

    @Override
    public Optional<Factura> read(Integer id) {
        Factura factura = this.entityManager.find(Factura.class, id);
        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAll() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Factura> readByNumber(String numero) {
        TypedQuery<Factura> query = this.entityManager.createQuery(
                "SELECT f FROM Factura f WHERE f.nFactura = :numeroVariable",
                Factura.class);
        query.setParameter("numeroVariable", numero);
        return query.getResultStream().findFirst();
    }

    @Override
    public Optional<Factura> readByNumberNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas f WHERE f.fact_n_Fact = :numeroVariable",
                Factura.class);

        myQuery.setParameter("numeroVariable", numero);
        Factura factura = (Factura) myQuery.getSingleResult();
        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas",
                Factura.class);

        return myQuery.getResultList();
    }

    @Override
    public void update(Factura factura) {
        // TODO Auto-generated method stub
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }
}
