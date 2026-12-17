package org.example.examenaxityback.service.Impl;

import org.example.examenaxityback.dto.EmpleadoDto;
import org.example.examenaxityback.model.Empleado;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IEmpleadoService {

    List<EmpleadoDto> getAllEmpleados();

    ResponseEntity<EmpleadoDto> getEmpleado(Long idEmpleado);

    ResponseEntity<?> createEmpleado(EmpleadoDto empleadoDto);



}
