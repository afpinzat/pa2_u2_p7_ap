package uce.edu.ec.pa.grupo.u2.pedidos.application;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional 
public class ClienteService {

     @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteRepository.read(id);
    }

    public Optional<Cliente> buscarPorCedula(String cedula) {
        return this.clienteRepository.readByCedula(cedula);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }
}
