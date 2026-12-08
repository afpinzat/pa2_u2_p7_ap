package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;

@ApplicationScoped
@Transactional 
public class PedidoRepositoryImpl implements PedidoRepository {

    // Entityt manager es la interfaz q me permite interactuar desde mi repository
    // con mi base de datos
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido); // hace el insert
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        // TODO Auto-generated method stub
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query2 = this.entityManager.createQuery(
                "SELECT p FROM Pedido p",
                Pedido.class);
        return query2.getResultList();
    }

    @MedirTiempo 
    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
                Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;

        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);
    }

    @MedirTiempo 
    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos",
                Pedido.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        // TODO Auto-generated method stub
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
                Pedido.class);
        myQuery.setParameter("numero", numero);
        Pedido pedido = (Pedido) myQuery.getSingleResult();
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        myQuery.setParameter("numero", numero);
        Pedido pedido = null;

        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);

    }

    @MedirTiempo 
    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        myQuery.setParameter("producto", producto);
        Pedido pedido = null;

        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative",
                Pedido.class);
        myQuery.setParameter("numero", numero);

        Pedido pedido = null;

        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        // TODO Auto-generated method stub
        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",
                Pedido.class);
        myQuery.setParameter("producto", producto);

        Pedido pedido = null;

        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);

    }

    @Override
    public Optional<Pedido> readByNumberCriterio(String numeroParametro) {
        // 1. Creamos la clase que va ha construir la consulta
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definimos que me va a responder la consulta
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pedido> entidad = miQuery.from(Pedido.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condicion es un predicado, y se pueden concatenar con and() o or()
        // numero = "numero"
        Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);

        // 5. Definimos el SELECT de la consulta
        miQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);

        Pedido pedido = null;

        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);

    }

    @MedirTiempo 
    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        // TODO Auto-generated method stub
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = miQuery.from(Pedido.class);

        // Para mas de 1 predicado se debe definir una lista de predicados
        List<Predicate> condiciones = new ArrayList<>();

        if(numero!=null){
        Predicate condicionNumero = miBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        // producto like %producto%
        
         if(numero!=null){
        Predicate condicionProducto = miBuilder.like(entidad.get("producto"), "%" + producto + "%");
        condiciones.add(condicionProducto);
         }
        // precio>= precioMinimo
         if(numero!=null){
        Predicate condicionPrecio = miBuilder.greaterThanOrEqualTo(entidad.get("producto"), "%" + producto + "%");
        condiciones.add(condicionPrecio);
         }
         // 5. Definimos el SELECT de la consulta
        miQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);

        return query.getResultList();
    }

}
