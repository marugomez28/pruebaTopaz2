package com.example.librobackend.controller;

import com.example.librobackend.entity.Libro;
import com.example.librobackend.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController //Indicamos a java que es eun controller api rest
@RequestMapping("/api/libros")// URL BASE
@CrossOrigin(origins = "*")//Habilitamos cords para no tener problemas en el momento de hace petciones desde el navegador
public class LibroController {

    //inyectamos la dependencia
    @Autowired
    private LibroService libroService;

    //GET
    @GetMapping
    public List<Libro> listar (){
        return  libroService.obtenerTodos();
    }

    //GET Buscar por id
    @GetMapping("/{id}")
    public Libro buscarPorId (@PathVariable Long id){
        return libroService.ObtenerPorId(id);
    }
    // POST para crear un libro
    @PostMapping
    public Libro crear(@RequestBody Libro libro){
        return libroService.guardar(libro);
    }

    @PutMapping("/{id}")
    public Libro actualizar(@PathVariable Long id,@RequestBody Libro libro){
        return  libroService.actualizar(id,libro);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        libroService.eliminar(id);
    }

}
