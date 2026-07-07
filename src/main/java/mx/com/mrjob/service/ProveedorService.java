package mx.com.mrjob.service;

import mx.com.mrjob.dto.ProveedorDto;
import mx.com.mrjob.dto.ResponseDto;

public interface ProveedorService {

	ResponseDto getProveedor();

	ResponseDto getProveedorById(Integer idProveedor);

	ResponseDto insertProveedor(ProveedorDto proveedor);

	ResponseDto updateProveedor(ProveedorDto proveedor);

	ResponseDto deleteProveedor(Long id);
	
	ResponseDto validarProveedor(ProveedorDto proveedor);

}
