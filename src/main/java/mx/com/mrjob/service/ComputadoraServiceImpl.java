package mx.com.mrjob.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.com.mrjob.dto.ComputadoraDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.ComputadoraRepository;

//Se maneja la logica del negocio
//Validaciones
//Si el correo no es nulo, no es vacio
//Si es menor que, mayor que, si es un valor especifico
//El usuario no puede ser borrado ya que tiene ventas realizadas
@Service
public class ComputadoraServiceImpl implements ComputadoraService {

	@Autowired
	private ComputadoraRepository computadoraRepository;

	@Override
	public ResponseDto getComputadora() {
		ResponseDto response = new ResponseDto();

		try {
			List<ComputadoraDto> computadora = computadoraRepository.getComputadora();

			if (computadora != null && !computadora.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de computadoras obtenidos");
				response.setContent(computadora);
			} else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron computadoras");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al consultar las computadora, verifique");
		}

		return response;
	}

	@Override
	public ResponseDto getComputadoraById(Integer idComputadora) {
		ResponseDto response = new ResponseDto();

		try {
			ComputadoraDto computadora = computadoraRepository.getComputadoraById(idComputadora);

			if (computadora != null ) {
				response.setCode(1);
				response.setMessage("Registros de Computadoras obtenidos");
				response.setContent(computadora);
			} else {

				response.setCode(-1);
				response.setMessage("No se obtuvieron computadoras");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar las computadora, verifique");
		}

		return response;
	}

	@Override
	public ResponseDto insertComputadora(ComputadoraDto computadora) {
		ResponseDto response = new ResponseDto();

		try {
			response = validarComputadora(computadora);
			
			if (response.getCode() == -1) {
				return response;
			} 
			Integer insertResponse = computadoraRepository.insertComputadora(computadora);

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
			response.setMessage("Error al insertar las computadora, verifique");
		}

		return response;
	}

	@Override
	public ResponseDto updateComputadora(ComputadoraDto computadora) {
		ResponseDto response = new ResponseDto();

		try {
			response = validarComputadora(computadora);
			
			if (response.getCode() == -1) {
				return response;
			} 
			
			Integer updateResponse = computadoraRepository.updateComputadora(computadora);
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
			response.setMessage("Error al actualizar las computadora, verifique");
		}

		return response;
	}

	@Override
	public ResponseDto deleteComputadora(Long id) {

	    ResponseDto response = new ResponseDto();
	    try {

	        Integer deleteResponse = computadoraRepository.deleteComputadora(id);

	        if (deleteResponse == 1) {
	            response.setCode(1);
	            response.setMessage("Se eliminó correctamente");
	        } else {
	            response.setCode(-1);
	            response.setMessage("No se eliminaron registros");
	        }

	    } catch (Exception e) {
	        response.setCode(-100);
	        response.setMessage("Error al eliminar la computadora");
	    }

	    return response;
	}
	
	@Override
	public ResponseDto validarComputadora (ComputadoraDto computadora) {
		ResponseDto response = new ResponseDto();
		StringBuilder sb = new StringBuilder();
		try {
		if (computadora.getMarca() != null && computadora.getMarca().length() > 30) {
			sb.append("La Marca no puede tener mas de 30 caracteres.\n");
		}
		if (computadora.getModelo() != null && computadora.getModelo().length() > 50) {
			sb.append("El Modelo no puede tener mas de 50 caracteres.\n");
		}
		if (computadora.getProcesador() != null && computadora.getProcesador().length() > 50) {
			sb.append("El Procesador no puede tener mas de 50 caracteres.\n");
		}
		if (computadora.getRam() != null && computadora.getRam().length() > 20) {
			sb.append("La Ram no puede tener mas de 20 caracteres.\n");
		}
		if (computadora.getStock() > 99999) {
			sb.append("El Stock no puede ser mayor a 99999.\n");
		}
		if (computadora.getPrecio() != null && computadora.getPrecio().compareTo(new BigDecimal("999999.99")) > 0) {
			sb.append("El Precio no puede ser mayor a 999999.99.\n");
		}
		Integer existe = computadoraRepository.existeProveedor(computadora.getIdProveedor());
		if (existe ==0) {
			sb.append("El Proveedor no existe.\n");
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
