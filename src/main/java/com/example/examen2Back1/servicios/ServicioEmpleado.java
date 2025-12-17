package com.example.examen2Back1.servicios;

import com.example.examen2Back1.modelos.Comic;
import com.example.examen2Back1.modelos.Empleado;
import com.example.examen2Back1.repositorios.IComicRepositorio;
import com.example.examen2Back1.repositorios.IEmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioEmpleado {
    @Autowired
    private IEmpleadoRepositorio repositorio;

    public Empleado guardarEmpleado (Empleado datosEmpleado) {
        return this.repositorio.save(datosEmpleado);
    }


}
