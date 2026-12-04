package uce.edu.ec.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    // Created
    public void create(Cliente cliente);

    // Read por id
    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByCedula(String cedula);

    public Optional<Cliente> readByCedulaNative(String cedula);

    public Optional<Cliente> readByCedulaNamed(String cedula);

    public Optional<Cliente> readByCedulaNamedNative(String cedula);

    public Optional<Cliente> readByNombre(String nombre);

    public Optional<Cliente> readByNombreNamedNative(String nombre);

    public List<Cliente> readAll();

    public List<Cliente> readAllNative();

    // Update
    public void update(Cliente cliente);

    // Delete
    public void delete(Integer id);
}
