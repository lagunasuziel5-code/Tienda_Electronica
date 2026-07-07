package mx.com.mrjob.service;

import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.dto.VentaDto;

public interface VentaService {

	ResponseDto getVenta();

	ResponseDto getVentaById(Integer idVenta);

	ResponseDto insertVenta(VentaDto venta);

	ResponseDto updateVenta(VentaDto venta);

	ResponseDto deleteVenta(Long id);
	
	ResponseDto validarVenta(VentaDto venta);
}
