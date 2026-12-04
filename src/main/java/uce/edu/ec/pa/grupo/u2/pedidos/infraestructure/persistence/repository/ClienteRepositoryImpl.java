package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente); // hace el insert
    }

    @Override
    public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByCedula(String cedula) {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c WHERE c.cedula = :cedulaVariable",
                Cliente.class);
        query.setParameter("cedulaVariable", cedula);
        return query.getResultStream().findFirst();
    }


    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c",
                Cliente.class);

        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByCedulaNative(String cedula) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.cli_cedula = :cedulaVariable",
                Cliente.class);

        myQuery.setParameter("cedulaVariable", cedula);
        Cliente cliente = (Cliente) myQuery.getSingleResult();
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes",
                Cliente.class);

        return myQuery.getResultList();
    }

    @Override
    public void update(Cliente cliente) {
        // TODO Auto-generated method stub
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }
}
