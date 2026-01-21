package com.mx.Libros_Librerias.metodos;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mx.Libros_Librerias.dto.Respuesta;
import com.mx.Libros_Librerias.entidad.Libro;

public interface MetodosLibros {

    public Respuesta guardar(Libro libro);

    public Respuesta editar(Libro libro);

    public Respuesta eliminar(Libro libro);

    public ResponseEntity<Libro> buscar(String isbn);

    public ResponseEntity<List<Libro>> mostrar();
}
