package org.example.examenaxityback.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.examenaxityback.dto.EmpleadoDto;
import org.example.examenaxityback.service.Impl.IEmpleadoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class EmpleadoController {

    private final IEmpleadoService empleadoService;


    @GetMapping("empleado/{id}")
    public ResponseEntity<?> getCliente(@PathVariable Long id){
        return empleadoService.getEmpleado(id);
    }

    @PostMapping("empleado")
    public ResponseEntity<?> saveCliente(@RequestBody @Valid EmpleadoDto empleadoDto){
        return empleadoService.createEmpleado(empleadoDto);
    }

}
