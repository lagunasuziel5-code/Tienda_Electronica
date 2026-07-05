package mx.com.mrjob.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.mrjob.dto.ClienteDto;

import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService {
	
	@Autowired
	private ClienteRepository  clienteRepository;

	@Override
	public ResponseDto getCliente() {
		ResponseDto response = new ResponseDto();

		try {
			List<ClienteDto> cliente = clienteRepository.getCliente();

			if (cliente != null && !cliente.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de computadoras obtenidos");
				response.setContent(cliente);
			} else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron clientes");
			}
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al consultar los clientes, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto getClienteById(Integer idCliente) {
		ResponseDto response = new ResponseDto();
		try {
			ClienteDto cliente = clienteRepository.getClienteById(idCliente);

			if (cliente != null ) {
				response.setCode(1);
				response.setMessage("Registros de Clientes obtenidos");
				response.setContent(cliente);
			} else {

				response.setCode(-1);
				response.setMessage("No se obtuvieron clientes");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los clientes, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto insertCliente(ClienteDto cliente) {
		ResponseDto response = new ResponseDto();
		try {
			response = validarCliente(cliente);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer insertResponse = clienteRepository.insertCliente(cliente);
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
			response.setMessage("Error al insertar los clientes, verifique");
		}
		
		return response;
	}

	@Override
	public ResponseDto updateCliente(ClienteDto cliente) {
		ResponseDto response = new ResponseDto();
		try {
			response = validarCliente(cliente);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer updateResponse = clienteRepository.updateCliente(cliente);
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
	public ResponseDto deleteCliente(Long id) {
		ResponseDto response = new ResponseDto();
	    try {

	        Integer deleteResponse = clienteRepository.deleteCliente(id);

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
	public ResponseDto validarCliente(ClienteDto cliente) {
		ResponseDto response = new ResponseDto();
		StringBuilder sb = new StringBuilder();
		try {
			if (cliente.getNombre() != null && cliente.getNombre().length() > 50) {
				sb.append("El Nombre no puede tener mas de 50 caracteres.\n");
			}
			if (cliente.getTelefono() != null && cliente.getTelefono().length() > 15) {
				sb.append("El Telefono no puede tener mas de 15 caracteres.\n");
			}
			if (cliente.getEmail() != null && cliente.getEmail().length() > 50) {
				sb.append("El Email no puede tener mas de 50 caracteres.\n");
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
