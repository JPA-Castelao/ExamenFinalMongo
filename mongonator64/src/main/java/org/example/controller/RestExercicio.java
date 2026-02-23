package org.example.controller;

import org.example.model.Exercicio;
import org.example.service.ExercicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestExercicio.MAPPING)
public class RestExercicio {


    @Autowired
    private ExercicioService exercicioService;

    public static final String MAPPING = "Mongo/probas/videoxogo";

    @PostMapping("/Insertar")
    public ResponseEntity<Exercicio> insertarExercicio(@RequestBody Exercicio exercicio) {


        Exercicio novoExercicio = exercicioService.crearExercicio(exercicio);
        if (novoExercicio != null) {
            return new ResponseEntity<>(novoExercicio, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/LeerTodosExercicios")
    public ResponseEntity<List<Exercicio>> leer() {
        List<Exercicio> todos = exercicioService.findAll();
        return new ResponseEntity<>(todos, HttpStatus.OK);
    }

    @DeleteMapping("/BorrarTodo")
    public ResponseEntity<Void> borrar() {
        exercicioService.borrarTodo();
        return ResponseEntity.noContent().build();
    }



}
