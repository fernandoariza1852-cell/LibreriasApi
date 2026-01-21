package com.mx.Libros_Librerias.entidad;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "LIBRERIAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libreria {

    @Id
    private int numero;
    private String nombre;
    private String ciudad;
    private int anios;
    private String tamano;
    private int estrellas;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
        name = "LIBROS_LIBRERIA",
        joinColumns = @JoinColumn(name = "LIBRERIA_ID"),
        inverseJoinColumns = @JoinColumn(name = "ISBN")
    )
    private List<Libro> libros = new ArrayList<>();
}
