package mx.com.mrjob.service;

import mx.com.mrjob.dto.EmpleadoDto;
import mx.com.mrjob.dto.ResponseDto;

public interface EmpleadoService {

	ResponseDto getEmpleado();

	ResponseDto getEmpleadoById(Integer idEmpleado);

	ResponseDto insertEmpleado(EmpleadoDto empleado);

	ResponseDto updateEmpleado(EmpleadoDto empleado);

	ResponseDto deleteEmpleado(Long id);
	
	ResponseDto validarEmpleado(EmpleadoDto empleado);
	
	

}
