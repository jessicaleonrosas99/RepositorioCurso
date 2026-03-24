package com.mx.proyecto.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.proyecto.Entity.Book;


@RestController
@RequestMapping("/api/books")
public class BookController {

    //Lista estatica
    private static List<Book> books = new ArrayList();

    //Bloque estatico para inicializar los datos
    static{
    books.add(new Book(1, "El principito", "Antonie de Saint-Exupery",15.5));
    books.add(new Book(2, "Cien años de soledad","Gabriel Garcia Marquez",25));
    }

    //endpoint GET para obtener datos de los libros
    @GetMapping
    public List <Book> getAllBooks(){
        return books;
    }

    //endpoint GET para obtener datos de un libro por id
    @GetMapping("/{id}")
    public ResponseEntity getBookById(@PathVariable int id) { //metodo que recibe el id y devuelve una resuesta http
        
        //recorre la lista buscando el libroo del id indicado
        for(Book book : books){
            if(book.getId() == id){
                return ResponseEntity.ok(book); //si lo encuentra deuelve el libro
            }
        }
        //Si no lo encuentra
        return ResponseEntity
        .status(404)
        .body("\"error\": \"Libro no encontrado\"}");
    }
    

}
