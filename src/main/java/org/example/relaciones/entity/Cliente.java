package org.example.relaciones.entity;
import jakarta.persistence.*;
import org.hibernate.engine.internal.Cascade;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @OneToMany(mappedBy="cliente", cascade=CascadeType.PERSIST)
    private List<Pedido> pedidos= new ArrayList<>();;

    public Long getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}
