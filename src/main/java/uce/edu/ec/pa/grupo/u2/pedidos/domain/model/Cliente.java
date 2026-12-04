package uce.edu.ec.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries ({
@NamedQuery (name = "Cliente.buscarPorCedula", query = "SELECT c FROM Cliente c WHERE c.cedula = :cedula"),
@NamedQuery (name = "Cliente.buscarPorNombre", query = "SELECT c FROM Cliente c WHERE c.nombre = :nombre")
})

@NamedNativeQueries({
        @NamedNativeQuery(name = "Cliente.buscarPorCedulaNamedNative", query = "SELECT * FROM clientes WHERE cli_cedula = :cedula", resultClass = Cliente.class),
        @NamedNativeQuery(name = "Cliente.buscarPorNombreNamedNative", query = "SELECT * FROM clientes WHERE cli_nombre = :nombre", resultClass = Cliente.class)
})

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id 
    @SequenceGenerator (name = "pedido_seq", sequenceName = "pedido_seq_db", allocationSize = 1) //le doy un nombre que le doy al objeto, mapeo al nombre de la secuencia, le deigo en cuanto va a incrementar
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "pedido_seq") 
    @Column (name = "cli_id")
    private Integer id;

    @Column (name = "cli_nombre") 
    private String nombre;
    @Column (name = "cli_cedula") 
    private String cedula;
    @Column (name = "cli_mail") 
    private String mail;
    @Column (name = "cli_telefono") 
    private String nTelefono;

    public Cliente() {
    }

    public Cliente(Integer id, String nombre, String cedula, String mail, String nTelefono) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.mail = mail;
        this.nTelefono = nTelefono;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getnTelefono() {
        return nTelefono;
    }

    public void setnTelefono(String nTelefono) {
        this.nTelefono = nTelefono;
    }

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + ", mail=" + mail + ", nTelefono="
                + nTelefono + "]";
    }


}
