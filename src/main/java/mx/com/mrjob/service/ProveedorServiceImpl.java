package mx.com.mrjob.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.com.mrjob.dto.ProveedorDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService {
	
	@Autowired
	private ProveedorRepository  proveedorRepository;

	@Override
	public ResponseDto getProveedor() {
		ResponseDto response = new ResponseDto();

		try {
			List<ProveedorDto> proveedor = proveedorRepository.getProveedor();

			if (proveedor != null && !proveedor.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de proveedores obtenidos");
				response.setContent(proveedor);
			} else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron proveedores");
			}
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al consultar los proveedores, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto getProveedorById(Integer idProveedor) {
		ResponseDto response = new ResponseDto();
		try {
			ProveedorDto proveedor = proveedorRepository.getProveedorById(idProveedor);

			if (proveedor != null ) {
				response.setCode(1);
				response.setMessage("Registros de Proveedores obtenidos");
				response.setContent(proveedor);
			} else {

				response.setCode(-1);
				response.setMessage("No se obtuvieron Proveedores");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los Proveedores, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto insertProveedor(ProveedorDto proveedor) {
		ResponseDto response = new ResponseDto();
		try {
			response = validarProveedor(proveedor);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer insertResponse = proveedorRepository.insertProveedor(proveedor);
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
			response.setMessage("Error al insertar los Proveedores, verifique");
		}
		
		return response;
	}

	@Override
	public ResponseDto updateProveedor(ProveedorDto proveedor) {
		ResponseDto response = new ResponseDto();
		try {
			response = validarProveedor(proveedor);
			
			if (response.getCode() == -1) {
				return response;
			}
			Integer updateResponse = proveedorRepository.updateProveedor(proveedor);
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
			response.setMessage("Error al actualizar los Proveedores, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto deleteProveedor(Long id) {
		ResponseDto response = new ResponseDto();
	    try {

	        Integer deleteResponse = proveedorRepository.deleteProveedor(id);

	        if (deleteResponse == 1) {
	            response.setCode(1);
	            response.setMessage("Se eliminó correctamente");
	        } else {
	            response.setCode(-1);
	            response.setMessage("No se eliminaron registros");
	        }

	    } catch (Exception e) {
	        response.setCode(-100);
	        response.setMessage("Error al eliminar el proveedor");
	    }
		return response;
	}

	@Override
	public ResponseDto validarProveedor(ProveedorDto proveedor) {
		ResponseDto response = new ResponseDto();
		StringBuilder sb = new StringBuilder();
		try {
			if (proveedor.getNombreProveedor() != null && proveedor.getNombreProveedor().length() > 50) {
				sb.append("El Nombre no puede tener mas de 50 caracteres.\n");
			}
			if (proveedor.getTelefono() != null && proveedor.getTelefono().length() > 15) {
				sb.append("El Telefono no puede tener mas de 15 caracteres.\n");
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
