package mx.com.mrjob.repository;

import java.util.List;


import mx.com.mrjob.dto.VentaDto;

public interface VentaRepository {

	
	List<VentaDto> getVenta();

	VentaDto getVentaById(Integer idVenta);

	Integer insertVenta(VentaDto venta);

	Integer updateVenta(VentaDto venta);

	Integer deleteVenta(Long id);
	
	Integer existeCliente (Long idCliente);
	
	Integer existeEmpleado (Long idEmpleado);
	
	Integer existeComputadora (Long idComputadora);
}
