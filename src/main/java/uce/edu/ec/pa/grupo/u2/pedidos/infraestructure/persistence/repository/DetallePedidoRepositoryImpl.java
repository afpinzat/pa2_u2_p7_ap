package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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
        TypedQuery<DetallePedido> query = this.entityManager.createQuery(
                "SELECT dp FROM DetallePedido dp",
                DetallePedido.class);

        return query.getResultList();
    }

    @Override
    public Optional<DetallePedido> readByNombreProductoNative(String nProducto) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedidos dp WHERE dp.det_pedd_nombre_producto = :nProductoVariable",
                DetallePedido.class);

        myQuery.setParameter("nProductoVariable", nProducto);
        DetallePedido detallePedido = (DetallePedido) myQuery.getSingleResult();
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public List<DetallePedido> readAllNative() {

          Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedidos",
                DetallePedido.class);

        return myQuery.getResultList();
    }

        @Override
    public Optional<DetallePedido> readByNombreProductoNamed(String nProducto) {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorNombreProducto", DetallePedido.class);
        myQuery.setParameter("nombreProducto", nProducto);
        DetallePedido detallePedido = null;

        if(!myQuery.getResultList().isEmpty()){
            detallePedido = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(detallePedido);
        
    }

    @Override
    public Optional<DetallePedido> readByCantidad(Integer cantidad) {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorCantidad", DetallePedido.class);
        myQuery.setParameter("cantidad", cantidad);
        DetallePedido detallePedido = null;

        if(!myQuery.getResultList().isEmpty()){
            detallePedido = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public Optional<DetallePedido> readByNombreProductoNamedNative(String nombreProducto) {
         TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorNombreProductoNamedNative", DetallePedido.class);
        myQuery.setParameter("nombreProducto", nombreProducto);

        DetallePedido detallePedido = null;

        if(!myQuery.getResultList().isEmpty()){
            detallePedido = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad) {
        // TODO Auto-generated method stub
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorCantidadNamedNative", DetallePedido.class);
        myQuery.setParameter("cantidad", cantidad);

        DetallePedido detallePedido = null;

        if(!myQuery.getResultList().isEmpty()){
            detallePedido = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(detallePedido);
        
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
