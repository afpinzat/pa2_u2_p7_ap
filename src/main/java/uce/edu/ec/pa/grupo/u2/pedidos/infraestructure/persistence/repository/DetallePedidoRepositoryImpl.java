package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;

@ApplicationScoped 
public class DetallePedidoRepositoryImpl implements DetallePedidoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(DetallePedido detallePedido) {
       this.entityManager.persist(detallePedido); //hace el insert
    }

     @Override
    public Optional<DetallePedido> read(Integer id) {
        DetallePedido detallePedido = this.entityManager.find(DetallePedido.class, id);
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public Optional<DetallePedido> readByNombreProducto(String nProducto) {
        TypedQuery<DetallePedido> query = this.entityManager.createQuery(
                "SELECT dp FROM DetallePedido dp WHERE dp.nombreProducto = :nProductoVariable",
                DetallePedido.class);
        query.setParameter("nProductoVariable", nProducto);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<DetallePedido> readAll() {

        return null;
    }


    @Override
    public void update(DetallePedido detallePedido) {
        // TODO Auto-generated method stub
        this.entityManager.merge(detallePedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<DetallePedido> detallePedido = this.read(id);
        detallePedido.ifPresent(this.entityManager::remove);
    }
}
