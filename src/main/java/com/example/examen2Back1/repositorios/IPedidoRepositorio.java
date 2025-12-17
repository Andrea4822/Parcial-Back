package com.example.examen2Back1.repositorios;

import com.example.examen2Back1.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPedidoRepositorio extends JpaRepository<Pedido, Long> {
}
