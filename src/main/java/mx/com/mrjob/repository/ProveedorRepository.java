package mx.com.mrjob.repository;

import java.util.List;


import mx.com.mrjob.dto.ProveedorDto;

public interface ProveedorRepository {
	
	List<ProveedorDto> getProveedor();

	ProveedorDto getProveedorById(Integer idProveedor);

	Integer insertProveedor(ProveedorDto proveedor);

	Integer updateProveedor(ProveedorDto proveedor);

	Integer deleteProveedor(Long id);

}
