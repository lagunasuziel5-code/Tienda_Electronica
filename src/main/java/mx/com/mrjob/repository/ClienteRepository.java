package mx.com.mrjob.repository;

import java.util.List;

import mx.com.mrjob.dto.ClienteDto;


public interface ClienteRepository {
	
	List<ClienteDto> getCliente();

	ClienteDto getClienteById(Integer idCliente);

	Integer insertCliente(ClienteDto cliente);

	Integer updateCliente(ClienteDto cliente);

	Integer deleteCliente(Long id);
}
