package mx.com.mrjob.repository;

import java.util.List;

import mx.com.mrjob.dto.EmpleadoDto;

public interface EmpleadoRepository {
	
	List<EmpleadoDto> getEmpleado();
	
	EmpleadoDto getEmpleadoById(Integer idEmpleado);

	Integer insertEmpleado(EmpleadoDto empleado);

	Integer updateEmpleado(EmpleadoDto empleado);

	Integer deleteEmpleado(Long id);
}
