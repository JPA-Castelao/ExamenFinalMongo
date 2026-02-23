package org.example;

import org.example.model.Exercicio;
import org.example.model.Inimigo;
import org.example.model.Protagonista;
import org.example.model.Videoxogo;
import org.example.service.ConexionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Secuencia {
    @Autowired
    private final ConexionService conexionService;


    public Secuencia(ConexionService conexionService) {
        this.conexionService = conexionService;
    }

    public void exameSolucion() {

//        exercicio1();
//        exercicio2();
//        exercicio3();
//        exercicio4();
//        exercicio5();
        exercicio6();
        exercicio7();

    }

    private void exercicio1() {

        System.out.println("Execución Exercicio 1");
        List<Videoxogo> xogosEspadaMaestra = new ArrayList<>();
        xogosEspadaMaestra = conexionService.PGbuscarVideoxogoExemplo();

        Exercicio ex = new Exercicio();

        ex.setNombre("ejercicio1");
        ex.setListaVideoxogos(xogosEspadaMaestra);
        conexionService.mongoInsertarExercicio(ex);


        System.out.println("Fin Exercicio 1");
    }

    private void exercicio2() {
        System.out.println("Execución Exercicio 2");


        List<Videoxogo> xogosId3 = new ArrayList<>();
        xogosId3 = conexionService.PGBuscarProtagonistaId3();

        Exercicio ex = new Exercicio();

        ex.setNombre("ejercicio2");
        ex.setListaVideoxogos(xogosId3);
        conexionService.mongoInsertarExercicio(ex);

        System.out.println("Fin Exercicio 2");


    }

    private void exercicio3() {
        System.out.println("Execución Exercicio 3");


        List<Videoxogo> xogosId3 = new ArrayList<>();
        xogosId3 = conexionService.PGBuscarFrieza();

        Exercicio ex = new Exercicio();

        ex.setNombre("ejercicio3");
        ex.setListaVideoxogos(xogosId3);
        conexionService.mongoInsertarExercicio(ex);


        System.out.println("Fin Exercicio 3");

    }

    private void exercicio4() {
        System.out.println("Execución Exercicio 4");

        List<Exercicio> xogosId3 = new ArrayList<>();

        xogosId3 = conexionService.MongoBuscarTodo();

        for (Exercicio ex : xogosId3) {
            System.out.println("Id: " + ex.getId());
            System.out.println("Nome: " + ex.getNombre());

            for (Videoxogo vx : ex.getListaVideoxogos()) {
                System.out.println("Titulo: " + vx.getTitulo());
                System.out.println("Protagonista: " + vx.getProtagonista().toString());
                System.out.println("Inimigo: " + vx.getInimigo());
                System.out.println("Poder: " + vx.getProtagonista().getPoder());
            }
        }
        System.out.println("Fin Exercicio 4");

    }

    private void exercicio5() {
        System.out.println("Execución Exercicio 5");

        conexionService.MongoBorrarTodo();

        System.out.println("Fin Exercicio 5");

    }

    private void exercicio6() {

        System.out.println("Execución Exercicio 6");


        List<Videoxogo> xogosId3 = new ArrayList<>();
        xogosId3 = conexionService.PGBsucarVideoxogo2000();

        Exercicio ex = new Exercicio();

        ex.setNombre("ejercicio6");
        ex.setListaVideoxogos(xogosId3);
        conexionService.mongoInsertarExercicio(ex);


        System.out.println("Fin Exercicio 6");


    }

    private void exercicio7() {

        System.out.println("Execución Exercicio 7");


        for (Exercicio ex : conexionService.MongoBuscarTodo()) {

            if (ex.getNombre().equals("ejercicio6")) {
                ex = conexionService.ModificarNomeExercicio(ex, "ejercicio7");
            }


        }
        System.out.println("Fin Exercicio 7");


    }
}
