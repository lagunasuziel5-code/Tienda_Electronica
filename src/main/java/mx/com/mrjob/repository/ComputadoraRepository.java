package mx.com.mrjob.repository;

import java.util.List;

import mx.com.mrjob.dto.ComputadoraDto;

public interface ComputadoraRepository {
	
	List<ComputadoraDto> getComputadora();

	ComputadoraDto getComputadoraById(Integer idComputadora);

	Integer insertComputadora(ComputadoraDto computadora);

	Integer updateComputadora(ComputadoraDto computadora);

	Integer deleteComputadora(Long id);
	
	Integer existeProveedor (Long idProveedor);
}
