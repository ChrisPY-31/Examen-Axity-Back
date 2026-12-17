package org.example.examenaxityback.service;

import org.example.examenaxityback.Exceptions.ResourceNotFoundException;
import org.example.examenaxityback.dto.EmpleadoDto;
import org.example.examenaxityback.mapper.EmpleadoMapper;
import org.example.examenaxityback.model.Empleado;
import org.example.examenaxityback.payload.Mensaje;
import org.example.examenaxityback.repository.EmpleadoRepository;
import org.example.examenaxityback.service.Impl.IEmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService implements IEmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public List<EmpleadoDto> getAllEmpleados() {
        return List.of();
    }

    @Override
    public ResponseEntity<EmpleadoDto> getEmpleado(Long idEmpleado) {
        EmpleadoDto empleado = empleadoRepository
                .findById(idEmpleado)
                .map(EmpleadoMapper.INSTANCE::toEmpleadoDto)
                .orElseThrow(()-> new ResourceNotFoundException("Empleado" , "id", idEmpleado))
        ;
        return ResponseEntity.ok(empleado);
    }

    @Override
    public ResponseEntity<?> createEmpleado(EmpleadoDto empleadoDto) {
        Empleado empleado = empleadoRepository.save(EmpleadoMapper.INSTANCE.toEmpleado(empleadoDto));
        return new ResponseEntity<>(Mensaje.builder().mensaje("Empleado Creado con exito").object(empleado).build(), HttpStatus.CREATED);
    }
}
