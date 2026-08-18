package org.example.relaciones.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
class Estudiante{
    @Id
    private Long id;
    private String nombre;
    @ManyToMany(mappedBy = "estudiantes")
    private List<Curso> cursos;

    public Long getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public List<Curso> getCursos(){
        return cursos;
    }

}