package com.inventario.poligran.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.inventario.poligran.model.Inventario;
import com.inventario.poligran.repository.InventarioRepository;

import java.util.List;

@RestController
@RequestMapping("/api/inventarios")
public class InventarioController {

    @Autowired
    private InventarioRepository inventarioRepository;

    @GetMapping
    public List<Inventario> listar() {
        return inventarioRepository.findAll();
    }

    @PostMapping
    public Inventario crear(@RequestBody Inventario item) {
        return inventarioRepository.save(item);
    }

    @PutMapping("/{id}")
    public Inventario actualizar(@PathVariable Long id, @RequestBody Inventario item) {
        item.setId(id);
        return inventarioRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        inventarioRepository.deleteById(id);
        return "Item eliminado con ID: " + id;
    }
    
    @GetMapping("/buscar")
    public List<Inventario> buscarPorNombre(@RequestParam String nombre) {
        return inventarioRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    @GetMapping("/categoria/{categoria}")
    public List<Inventario> listarPorCategoria(@PathVariable String categoria) {
        return inventarioRepository.findByCategoria(categoria);
    }
    
    @GetMapping("/bajo-stock/{limite}")
    public List<Inventario> listarBajoStock(@PathVariable int limite) {
        return inventarioRepository.findByCantidadLessThan(limite);
    }



}


