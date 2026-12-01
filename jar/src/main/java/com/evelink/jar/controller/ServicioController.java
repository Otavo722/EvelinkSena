package com.evelink.jar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evelink.jar.model.Servicio;
import com.evelink.jar.service.ServicioService;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    // GET http://localhost:8080/api/servicios
    @GetMapping
    public List<Servicio> listar() {
        return servicioService.listarTodos();
    }

    // GET http://localhost:8080/api/servicios/1
    @GetMapping("/{id}")
    public ResponseEntity<Servicio> obtenerPorId(@PathVariable Integer id) {
        return servicioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST http://localhost:8080/api/servicios
    @PostMapping
    public Servicio crear(@RequestBody Servicio servicio) {
        return servicioService.guardar(servicio);
    }

    // PUT http://localhost:8080/api/servicios/1
    @PutMapping("/{id}")
    public ResponseEntity<Servicio> actualizar(@PathVariable Integer id, @RequestBody Servicio datosServicio) {
        return servicioService.buscarPorId(id)
                .map(servicioExistente -> {
                    // Aquí actualizas los campos de servicioExistente con datosServicio
                    return ResponseEntity.ok(servicioService.guardar(servicioExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE http://localhost:8080/api/servicios/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (servicioService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        servicioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
