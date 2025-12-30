package com.example.librobackend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity //Declaramos que este elemento entidad es especial y lo trataremos como una tabla de db
@Table(name= "libro")

public class Libro{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;//Long para evitar valores en 0, ya que id sera nuestro indentificador para realizar operaciones
    //como update

    @Column(length = 150, unique = true, nullable = false)
    private String nombre;

    @Column(length =300)
    private String descripcion;

    @Column (length = 150)
    private String autor;

    @Column (name = "fecha_publicacion")//snake_case para sql
    private LocalDate fechaPublicacion;//camelCase para java

    @Column (name = "numero_ejemplares")
    private Integer numeroEjemplares;

    @Column (precision =10, scale = 4)// utilzamos precicion para indicar el maximo de digitos que caben
    //Ponemos  saclae en 4 para contar los decimales no utilizo doble ya podria tener problemas para redondear
    private BigDecimal costo;

    // Creamos el constructor vacio
    public Libro(){}

//Getter
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getAutor() {
        return autor;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public Integer getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public BigDecimal getCosto() {
        return costo;
    }
//Setter
    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public void setNumeroEjemplares(Integer numeroEjemplares) {
        this.numeroEjemplares = numeroEjemplares;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

}