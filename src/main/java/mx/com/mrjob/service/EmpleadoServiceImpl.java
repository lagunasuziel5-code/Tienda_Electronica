package mx.com.mrjob.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.mrjob.dto.EmpleadoDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.EmpleadoRepository;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

	@Autowired
	private EmpleadoRepository empleadoRepository;

	@Override
	public ResponseDto getEmpleado() {
		ResponseDto response = new ResponseDto();
		
		try {
			List<EmpleadoDto> empleado = empleadoRepository.getEmpleado();
			
			if (empleado != null && !empleado.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de Empleados obtenidos");
				response.setContent(empleado);
			} else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron empleados");
			}
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al consultar los empleados, verifique");
		}
		
		return response;
	}

	@Override
	public ResponseDto getEmpleadoById(Integer idEmpleado) {
		ResponseDto response = new ResponseDto();
		
		try {
			EmpleadoDto empleado = empleadoRepository.getEmpleadoById(idEmpleado);

			if (empleado != null ) {
				response.setCode(1);
				response.setMessage("Registros de Empleados obtenidos");
				response.setContent(empleado);
			} else {

				response.setCode(-1);
				response.setMessage("No se obtuvieron Empleados");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los Empleados, verifique");
		}
		
		return response;
	}

	@Override
	public ResponseDto insertEmpleado(EmpleadoDto empleado) {
		ResponseDto response = new ResponseDto();
		
		try {
			response = validarEmpleado(empleado);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer insertResponse = empleadoRepository.insertEmpleado(empleado);
			if (insertResponse == 1) {
				response.setCode(1);
				response.setMessage("Se inserto correctamente");
			}else {
				response.setCode(-1);
				response.setMessage("No se pudo insertar");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("No se pudo insertar por algun valor nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al insertar los empleados, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto updateEmpleado(EmpleadoDto empleado) {
		ResponseDto response = new ResponseDto();
		
		try {
			response = validarEmpleado(empleado);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer updateResponse = empleadoRepository.updateEmpleado(empleado);
			if (updateResponse == 1) {
				response.setCode(1);
				response.setMessage("Se actualizo correctamente");
			}else {
				response.setCode(-1);
				response.setMessage("No se pudo actualizar");
				}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			nullPointerException.printStackTrace();
			response.setMessage("No se pudo actualizar por algun valor nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			exception.printStackTrace();
			response.setMessage("Error al actualizar los empleados, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto deleteEmpleado(Long id) {
		ResponseDto response = new ResponseDto();
		try {

	        Integer deleteResponse = empleadoRepository.deleteEmpleado(id);

	        if (deleteResponse == 1) {
	            response.setCode(1);
	            response.setMessage("Se eliminó correctamente");
	        } else {
	            response.setCode(-1);
	            response.setMessage("No se eliminaron registros");
	        }

	    } catch (Exception e) {
	        response.setCode(-100);
	        response.setMessage("Error al eliminar el Empleado");
	    }
		return response;
	}

	@Override
	public ResponseDto validarEmpleado(EmpleadoDto empleado) {
		ResponseDto response = new ResponseDto();
		StringBuilder sb = new StringBuilder();
		try {
			if (empleado.getNombre() != null && empleado.getNombre().length() > 50) {
				sb.append("El Nombre no puede tener mas de 50 caracteres.\n");
			}
			if (empleado.getEdad() > 99999) {
				sb.append("El Stock no puede ser mayor a 99999.\n");
			}
			if (empleado.getSexo() != null && empleado.getSexo().length() > 1) {
				sb.append("El Telefono no puede tener mas de 1 caracter.\n");
			}
			if (empleado.getSalario() != null && empleado.getSalario().compareTo(new BigDecimal("999999.99")) > 0) {
				sb.append("El Salario no puede ser mayor a 999999.99.\n");
			}
			if (empleado.getPuesto() != null && empleado.getPuesto().length() > 30) {
				sb.append("El Puesto no puede tener mas de 30 caracteres.\n");
			}
			if (empleado.getFechaContratacion() == null) {
			    sb.append("La fecha de contratación es obligatoria.\n");
			}
			if (sb.length() > 0) {
				response.setCode(-1);
				response.setMessage(sb.toString());
				return response;
			} else {
				response.setCode(1);
				response.setMessage("Validacion correcta");
			}
			}catch (Exception exception) {
				response.setCode(-1);
				exception.printStackTrace();
				response.setMessage("No se pudiero realizar las validaciones ");
			}
		return response;
	}
	
	

}
