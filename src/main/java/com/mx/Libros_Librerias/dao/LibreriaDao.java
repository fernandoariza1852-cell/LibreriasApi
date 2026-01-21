package com.mx.Libros_Librerias.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Libros_Librerias.entidad.Libreria;

public interface LibreriaDao extends JpaRepository<Libreria, Integer> {
}
