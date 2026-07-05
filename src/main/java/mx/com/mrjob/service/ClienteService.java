package mx.com.mrjob.service;

import mx.com.mrjob.dto.ClienteDto;

import mx.com.mrjob.dto.ResponseDto;

public interface ClienteService {

	ResponseDto getCliente();

	ResponseDto getClienteById(Integer idCliente);

	ResponseDto insertCliente(ClienteDto cliente);

	ResponseDto updateCliente(ClienteDto cliente);

	ResponseDto deleteCliente(Long id);
	
	ResponseDto validarCliente(ClienteDto cliente);
	

}
