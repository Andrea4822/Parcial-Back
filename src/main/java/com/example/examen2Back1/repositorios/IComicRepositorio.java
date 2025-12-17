package com.example.examen2Back1.repositorios;

import com.example.examen2Back1.modelos.Comic;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IComicRepositorio extends JpaRepository<Comic, Long> {
}
