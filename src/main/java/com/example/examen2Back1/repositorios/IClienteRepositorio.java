package com.example.examen2Back1.repositorios;

import com.example.examen2Back1.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepositorio extends JpaRepository<Cliente, Long> {
}
