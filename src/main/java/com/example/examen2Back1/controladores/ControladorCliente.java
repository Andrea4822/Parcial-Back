package com.example.examen2Back1.controladores;


import com.example.examen2Back1.modelos.Cliente;
import com.example.examen2Back1.servicios.ServicioCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/saludapi/v1/Cliente")

public class ControladorCliente {

    @Autowired
    ServicioCliente servicio;
    @PostMapping
    public ResponseEntity<Cliente> guardar(@RequestBody Cliente datos) {
        Cliente respuestaDelApi = this.servicio.guardarCliente(datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuestaDelApi);
    }
}
