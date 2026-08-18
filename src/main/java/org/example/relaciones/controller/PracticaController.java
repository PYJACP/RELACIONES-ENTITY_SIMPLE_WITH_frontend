package org.example.relaciones.controller;


import org.example.relaciones.entity.Cliente;
import org.example.relaciones.repository.ClienteRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import  org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PracticaController {
private final ClienteRepository clienteRepository;
public  PracticaController(ClienteRepository clienteRepository){
    this.clienteRepository=clienteRepository;
}


@GetMapping("/clientes")
public List<Cliente> listarClientes(){
    return clienteRepository.findAll();
}

@PostMapping("/clientes")
public Cliente crearcliente(@RequestBody Cliente cliente){
   return clienteRepository.save(cliente);
}




}
