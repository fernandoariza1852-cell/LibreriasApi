package com.mx.Libros_Librerias.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.Libros_Librerias.dao.LibreriaDao;
import com.mx.Libros_Librerias.dto.Respuesta;
import com.mx.Libros_Librerias.entidad.Libreria;
import com.mx.Libros_Librerias.entidad.Libro;
import com.mx.Libros_Librerias.metodos.MetodosLibreria;

@Service
public class LibreriaServicio implements MetodosLibreria {

    @Autowired
    LibreriaDao libreriaDao;

    @Override
    public Respuesta guardar(Libreria libreria) {
        Respuesta rs = new Respuesta();

        if (libreriaDao.existsById(libreria.getNumero())) {
            rs.setMensaje("La libreria no se guardo por que ya existe");
            rs.setSuccess(false);
            rs.setObj(libreria.getNumero());
            return rs;
        }

        for (Libreria l : libreriaDao.findAll()) {
            if (libreria.getNombre().equalsIgnoreCase(l.getNombre())) {
                rs.setMensaje("No se guardo la libreria por que su nombre ya existe");
                rs.setSuccess(false);
                rs.setObj(l);
                return rs;
            }
        }

        libreriaDao.save(libreria);
        rs.setMensaje("La libreria se agrego a la base de datos");
        rs.setSuccess(true);
        rs.setObj(libreria);
        return rs;
    }
    
    @Override
    public Respuesta editar(Libreria libreria) {
        Respuesta rs = new Respuesta();
        Libreria libreria_aux = libreriaDao.findById(libreria.getNumero()).orElse(null);
        if (libreria_aux != null) {
            libreria_aux.setAnios(libreria.getAnios());
            libreria_aux.setCiudad(libreria.getCiudad());
            libreria_aux.setEstrellas(libreria.getEstrellas());
            libreria_aux.setNombre(libreria.getNombre());
            libreria_aux.setTamano(libreria.getTamano());
            libreriaDao.save(libreria_aux);
            rs.setMensaje("La libreria ha sido editada");
            rs.setSuccess(true);
            rs.setObj(libreria_aux);
        } else {
            rs.setMensaje("La libreria que tratas de editar no existe");
            rs.setObj(libreria.getNumero());
            rs.setSuccess(false);
        }
        return rs;
    }

    @Override
    public Respuesta eliminar(Libreria libreria) {
        Respuesta rs = new Respuesta();
        libreria = libreriaDao.findById(libreria.getNumero()).orElse(null);
        if (libreria != null) {
            if (!libreria.getLibros().isEmpty()) {
                for (Libro l : libreria.getLibros()) {
                    l.getLibrerias().remove(libreria);
                }
                libreria.getLibros().clear();
            }
            rs.setObj(libreria);
            libreriaDao.delete(libreria);
            rs.setMensaje("La libreria ha sido eliminada");
            rs.setSuccess(true);
        } else {
            rs.setMensaje("La libreria que tratas de eliminar no existe");
            rs.setSuccess(false);
            rs.setObj(null);
        }
        return rs;
    }

    @Override
    public ResponseEntity<Libreria> buscar(int numero) {
        Libreria libreria = libreriaDao.findById(numero).orElse(null);
        if (libreria == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(libreria);
    }
    
    @Override
    public ResponseEntity<List<Libreria>> mostrar() {
        if (libreriaDao.findAll().isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(libreriaDao.findAll());
    }
}
