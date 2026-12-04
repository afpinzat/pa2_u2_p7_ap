package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
