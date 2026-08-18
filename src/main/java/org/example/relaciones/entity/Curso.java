package org.example.relaciones.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import java.util.List;

@Entity
class Curso{
   @Id
   private Long id;
   private  String nombre;
   @ManyToMany
   @JoinTable(name="estudiantes_curso",
           joinColumns=@JoinColumn(name="curso_id"),
inverseJoinColumns=@JoinColumn(name="estudiante_id")
   )
   private List<Estudiante> estudiantes;
   public Long getId(){
       return id;
   }
   public String getNombre(){
       return nombre;
   }
   public  List<Estudiante> getEstudiantes(){
       return estudiantes;
   }

}