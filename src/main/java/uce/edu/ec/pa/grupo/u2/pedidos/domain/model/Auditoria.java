package uce.edu.ec.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table (name = "auditorias")
@Entity 
public class Auditoria {

    @Id 
    @SequenceGenerator (name = "audi_seq", sequenceName = "audi_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    @Column (name = "audi_id")
    private Integer id;
    @Column (name = "audi_nombre")
    private String nombre;
    @Column (name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucion;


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
    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    
}
