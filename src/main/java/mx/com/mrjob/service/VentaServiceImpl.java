package mx.com.mrjob.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.dto.VentaDto;
import mx.com.mrjob.repository.VentaRepository;


@Service
public class VentaServiceImpl implements VentaService {
	
	@Autowired
	private VentaRepository ventaRepository;

	@Override
	public ResponseDto getVenta() {
		ResponseDto response = new ResponseDto();

		try {
			List<VentaDto> venta = ventaRepository.getVenta();

			if (venta != null && !venta.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de ventas obtenidos");
				response.setContent(venta);
			} else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron ventas");
			}
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			exception.printStackTrace();
			response.setCode(-100);
			response.setMessage("Error al consultar las ventas, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto getVentaById(Integer idVenta) {
		ResponseDto response = new ResponseDto();
		try {
			VentaDto venta = ventaRepository.getVentaById(idVenta);

			if (venta != null ) {
				response.setCode(1);
				response.setMessage("Registros de Ventas obtenidos");
				response.setContent(venta);
			} else {

				response.setCode(-1);
				response.setMessage("No se obtuvieron ventas");
			}
		} catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		} catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar las Ventas, verifique");
		}
		return response;
	}

	@Override
	public ResponseDto insertVenta(VentaDto venta) {
		ResponseDto response = new ResponseDto();

		try {
			response = validarVenta(venta);
			
			if (response.getCode() == -1) {
				return response;
			} 
			Integer insertResponse = ventaRepository.insertVenta(venta);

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
			response.setMessage("Error al insertar las Ventas  , verifique");
		}

		return response;
	}

	@Override
	public ResponseDto updateVenta(VentaDto venta) {
			ResponseDto response = new ResponseDto();

			try {
				response = validarVenta(venta);
				
				if (response.getCode() == -1) {
					return response;
				} 
				
				Integer updateResponse = ventaRepository.updateVenta(venta);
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
				response.setMessage("Error al actualizar las ventas, verifique");
			}

			return response;
	}

	@Override
	public ResponseDto deleteVenta(Long id) {
		 ResponseDto response = new ResponseDto();
		    try {

		        Integer deleteResponse = ventaRepository.deleteVenta(id);

		        if (deleteResponse == 1) {
		            response.setCode(1);
		            response.setMessage("Se eliminó correctamente");
		        } else {
		            response.setCode(-1);
		            response.setMessage("No se eliminaron registros");
		        }

		    } catch (Exception e) {
		        response.setCode(-100);
		        response.setMessage("Error al eliminar la venta");
		    }

		    return response;
	}

	@Override
	public ResponseDto validarVenta(VentaDto venta) {
		ResponseDto response = new ResponseDto();
		StringBuilder sb = new StringBuilder();
		try {
		
		if (venta.getCantidad() > 99999) {
			sb.append("La Cantidad no puede ser mayor a 99999.\n");
		}
		if (venta.getTotal() != null && venta.getTotal().compareTo(new BigDecimal("99999999.99")) > 0) {
			sb.append("El Total no puede ser mayor a 99999999.99.\n");
		}
		
		Integer existe = ventaRepository.existeCliente(venta.getIdCliente());
		if (existe ==0) {
			sb.append("El Cliente no existe.\n");
		}
		
		Integer existe1 = ventaRepository.existeEmpleado(venta.getIdEmpleado());
		if (existe1 ==0) {
			sb.append("El Empleado no existe.\n");
		}
		Integer existe2 = ventaRepository.existeComputadora(venta.getIdComputadora());
		if (existe2 ==0) {
			sb.append("La Computadora no existe.\n");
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
