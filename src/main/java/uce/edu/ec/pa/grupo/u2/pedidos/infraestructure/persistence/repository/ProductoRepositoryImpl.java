package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Producto;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;

@ApplicationScoped 
public class ProductoRepositoryImpl implements ProductoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
       this.entityManager.persist(producto); //hace el insert
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    

    @Override
    public List<Producto> readAll() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Producto> readByNombre(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createQuery(
                "SELECT p FROM Producto p WHERE p.nombre = :nombreVariable",
                Producto.class);
        query.setParameter("nombreVariable", nombre);
        return query.getResultStream().findFirst();
    }


     @Override
    public Optional<Producto> readByNombreNative(String nProducto) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :nProductoVariable",
                Producto.class);

        myQuery.setParameter("nProductoVariable", nProducto);
        Producto producto = (Producto) myQuery.getSingleResult();
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAllNative() {

          Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos",
                Producto.class);

        return myQuery.getResultList();
    }

        @Override
    public Optional<Producto> readByNombreNamed(String nombre) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        myQuery.setParameter("nombre", nombre);
        Producto producto = null;

        if(!myQuery.getResultList().isEmpty()){
            producto = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(producto);
        
    }

    @Override
    public Optional<Producto> readByStock(Integer stock) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorStock", Producto.class);
        myQuery.setParameter("stock", stock);
        Producto productoResult = null;

        if(!myQuery.getResultList().isEmpty()){
            productoResult = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(productoResult);
    }

    @Override
    public Optional<Producto> readByNombreNamedNative(String nombre) {
         TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative", Producto.class);
        myQuery.setParameter("nombre", nombre);

        Producto producto = null;

        if(!myQuery.getResultList().isEmpty()){
            producto = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByStockNamedNative(Integer stock) {
        // TODO Auto-generated method stub
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorStockNamedNative", Producto.class);
        myQuery.setParameter("stock", stock);

        Producto productoResult = null;

        if(!myQuery.getResultList().isEmpty()){
            productoResult = myQuery.getResultList().get(0);
        }
        
        return Optional.ofNullable(productoResult);
        
    }


    @Override
    public void update(Producto producto) {
        // TODO Auto-generated method stub
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }
}
