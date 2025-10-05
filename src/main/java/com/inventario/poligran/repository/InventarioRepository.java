package com.inventario.poligran.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventario.poligran.model.Inventario;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {
	
	List<Inventario> findByNombreContainingIgnoreCase(String nombre);
	
	List<Inventario> findByCategoria(String categoria);

	List<Inventario> findByCantidadLessThan(int cantidadMinima);
	
}

