package org.example.examenaxityback.mapper;

import org.example.examenaxityback.dto.EmpleadoDto;
import org.example.examenaxityback.model.Empleado;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EmpleadoMapper {

    EmpleadoMapper INSTANCE = Mappers.getMapper(EmpleadoMapper.class);

    Empleado toEmpleado (EmpleadoDto empleadoDto);

    EmpleadoDto toEmpleadoDto(Empleado empleado);
}
