package com.example.examen2Back1.servicios;

import com.example.examen2Back1.modelos.Empleado;
import com.example.examen2Back1.modelos.Pedido;
import com.example.examen2Back1.repositorios.IEmpleadoRepositorio;
import com.example.examen2Back1.repositorios.IPedidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioPedido {
    @Autowired
    private IPedidoRepositorio repositorio;

    public Pedido guardarPedido (Pedido datosPedido) {
        return this.repositorio.save(datosPedido);
    }
}
