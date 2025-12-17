package com.example.examen2Back1.repositorios;

import com.example.examen2Back1.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEmpleadoRepositorio extends JpaRepository<Empleado, Long> {
}
