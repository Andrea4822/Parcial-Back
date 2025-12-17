package com.example.examen2Back1.servicios;

import com.example.examen2Back1.modelos.Cliente;
import com.example.examen2Back1.modelos.Comic;
import com.example.examen2Back1.repositorios.IClienteRepositorio;
import com.example.examen2Back1.repositorios.IComicRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioComic {
    @Autowired
    private IComicRepositorio repositorio;

    public Comic guardarComic (Comic datosComic) {
        return this.repositorio.save(datosComic);
    }

}
