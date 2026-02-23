package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "Exercicio")
public class Exercicio {
    @Id
    private String id;
    private String nombre;

    private List<Videoxogo> listaVideoxogos;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Videoxogo> getListaVideoxogos() {
        return listaVideoxogos;
    }

    public void setListaVideoxogos(List<Videoxogo> listaVideoxogos) {
        this.listaVideoxogos = listaVideoxogos;
    }


}
