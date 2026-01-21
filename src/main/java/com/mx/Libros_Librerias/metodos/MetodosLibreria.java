package com.mx.Libros_Librerias.metodos;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mx.Libros_Librerias.dto.Respuesta;
import com.mx.Libros_Librerias.entidad.Libreria;

public interface MetodosLibreria {

    public Respuesta guardar(Libreria libreria);

    public Respuesta editar(Libreria libreria);

    public Respuesta eliminar(Libreria libreria);

    public ResponseEntity<Libreria> buscar(int numero);

    public ResponseEntity<List<Libreria>> mostrar();
}
