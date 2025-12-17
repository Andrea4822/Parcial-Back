package com.example.examen2Back1.servicios;

import com.example.examen2Back1.modelos.Cliente;
import com.example.examen2Back1.repositorios.IClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioCliente {
    @Autowired
    private IClienteRepositorio repositorio;

    public Cliente guardarCliente (Cliente datosCliente) {
        return this.repositorio.save(datosCliente);
    }

}
