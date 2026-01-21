package com.mx.Libros_Librerias.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.mx.Libros_Librerias.dao.LibroDao;
import com.mx.Libros_Librerias.dto.Respuesta;
import com.mx.Libros_Librerias.entidad.Libreria;
import com.mx.Libros_Librerias.entidad.Libro;
import com.mx.Libros_Librerias.metodos.MetodosLibros;

@Service
public class LibroService implements MetodosLibros {
    @Autowired
    LibroDao libroDao;

    @Override
    public Respuesta guardar(Libro libro){
        Respuesta rs = new Respuesta();
        if(libroDao.existsById(libro.getIsbn())){
            rs.setMensaje("El libro no se agrego por que ya existe su isbn");
            rs.setSuccess(false);
            rs.setObj(libro.getIsbn());
            return rs;
        }
        for(Libro l:libroDao.findAll()){
            if(libro.getTitulo().equalsIgnoreCase(l.getTitulo())){
                rs.setMensaje("No se agrego por que su titulo ya existe");
                rs.setSuccess(false);
                rs.setObj(l);
                return rs;
            }
        }
        libroDao.save(libro);
        rs.setMensaje("El libro se ha agregado a la base de datos");
        rs.setSuccess(true);
        rs.setObj(libro);
        return rs;
    }

    @Override
    public Respuesta editar(Libro libro) {
        Respuesta rs = new Respuesta();
        Libro libro_aux = libroDao.findById(libro.getIsbn()).orElse(null);
        if (libro_aux == null) {
            rs.setMensaje("El libro que tratas de editar no existe");
            rs.setSuccess(false);
            rs.setObj(libro.getIsbn());
            return rs;
        }

        libro_aux.setTitulo(libro.getTitulo());
        libro_aux.setAnio(libro.getAnio());
        libro_aux.setGenero(libro.getGenero());
        libro_aux.setIdioma(libro.getIdioma());
        libro_aux.setPaginas(libro.getPaginas());
        libro_aux.setPrecio(libro.getPrecio());

        libroDao.save(libro_aux);

        rs.setMensaje("El libro ha sido editado");
        rs.setSuccess(true);
        rs.setObj(libro_aux);
        return rs;
    }

    @Override
    public Respuesta eliminar(Libro libro) {
        Respuesta rs = new Respuesta();
        libro = libroDao.findById(libro.getIsbn()).orElse(null);
        if (libro == null) {
            rs.setMensaje("El libro que desea eliminar no existe");
            rs.setSuccess(false);
            rs.setObj(null);
            return null;
        }

        if (!libro.getLibrerias().isEmpty()) {
            for (Libreria l : libro.getLibrerias()) {
                l.getLibros().remove(libro);
            }
            libro.getLibrerias().clear();
        }

        rs.setObj(libro);
        libroDao.delete(libro);
        rs.setMensaje("El libro ha sido eliminado");
        rs.setSuccess(true);
        return rs;
    }

    @Override
    public ResponseEntity<Libro> buscar(String isbn) {
        Libro libro = libroDao.findById(isbn).orElse(null);
        if (libro == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(libro);
    }

    @Override
    public ResponseEntity<List<Libro>> mostrar() {
        if (libroDao.findAll().isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(libroDao.findAll());
    }
}

