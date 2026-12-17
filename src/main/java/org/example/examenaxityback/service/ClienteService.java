package org.example.examenaxityback.service;

import org.example.examenaxityback.dto.ClienteDto;
import org.example.examenaxityback.model.Cliente;
import org.example.examenaxityback.repository.ClienteRepository;
import org.example.examenaxityback.service.Impl.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService implements IClienteService {

    @Autowired
    private ClienteRepository clienteRepository;


    @Override
    public ClienteDto getCliente() {

        return null ;
    }
}
