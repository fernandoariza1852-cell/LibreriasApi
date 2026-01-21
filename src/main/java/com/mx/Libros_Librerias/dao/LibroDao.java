package com.mx.Libros_Librerias.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Libros_Librerias.entidad.Libro;

public interface LibroDao extends JpaRepository<Libro, String> {
}
