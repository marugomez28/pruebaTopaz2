package com.example.librobackend.service;
//Importamos entity y repository ademas de las librerias necesarias

import com.example.librobackend.entity.Libro;
import com.example.librobackend.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service //Le indicamos a spring que esta clase es un servicio
public class LibroService {
    @Autowired// Inyectamos la dependencia en este caso libroRepository
    private LibroRepository libroRepository;

    //Creamos el metodo para póder listar todos los libros
    public List<Libro> obtenerTodos(){
     return libroRepository.findAll();
    }
    //Creamos el metodo para Guardar el libro
    public  Libro guardar(Libro libro){
        return libroRepository.save(libro);
    }
    //Buscar libro por id
    public Libro ObtenerPorId(Long id){
        return libroRepository.findById(id).orElse(null);
    }

    //Metodo para modificar libro
    public Libro actualizar(Long id, Libro libroDetalles) {
        //Buscamos si el libro existe
        Libro libroExistente = libroRepository.findById(id).orElse(null);

        if (libroExistente != null) {
            //Actualizamos los campos uno por uno
            libroExistente.setNombre(libroDetalles.getNombre());
            libroExistente.setAutor(libroDetalles.getAutor());
            libroExistente.setCosto(libroDetalles.getCosto());
            libroExistente.setDescripcion(libroDetalles.getDescripcion());
            libroExistente.setFechaPublicacion(libroDetalles.getFechaPublicacion());
            libroExistente.setNumeroEjemplares(libroDetalles.getNumeroEjemplares());

            //Guardamos los cambios
            return libroRepository.save(libroExistente);
        }
        return null;
    }
   //Eliminar libro por id
  public void eliminar(Long id){
        libroRepository.deleteById(id);
  }


}
