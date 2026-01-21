package com.mx.Libros_Librerias.entidad;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "LIBROS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    private String isbn;
    private String titulo;
    private int anio;
    private double precio;
    private String idioma;
    private String paginas;
    private String genero;

    @ManyToMany(fetch = FetchType.EAGER, mappedBy = "libros")
    @JsonIgnore
    private List<Libreria> librerias = new ArrayList<>();
}
