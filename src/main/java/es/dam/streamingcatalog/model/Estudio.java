package es.dam.streamingcatalog.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "estudio")
public class Estudio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int fundacion;

    // Relación Uno a Muchos de Estudio con Pelicula
    @OneToMany(mappedBy = "estudio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)

    private List<Pelicula> peliculas = new ArrayList<>();

    public Estudio() {
    }

    public Estudio(String nombre, int fundacion) {
        this.nombre = nombre;
        this.fundacion = fundacion;
    }

    public void addPelicula(Pelicula p) {
        peliculas.add(p);
        p.setEstudio(this);
    }

    public void remuvePelicula(Pelicula p) {
        peliculas.remove(p);
        p.setEstudio(null);
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getFundacion() {
        return fundacion;
    }

    public void setFundacion(int fundacion) {
        this.fundacion = fundacion;
    }

}
