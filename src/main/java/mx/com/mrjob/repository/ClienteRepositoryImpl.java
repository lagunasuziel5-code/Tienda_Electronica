package mx.com.mrjob.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.com.mrjob.dto.ClienteDto;
import mx.com.mrjob.mapper.ClienteMapper;


@Repository
public class ClienteRepositoryImpl implements ClienteRepository{
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ClienteDto> getCliente() {
		return jdbcTemplate.query("SELECT * FROM CLIENTE WHERE ACTIVO = 1", new ClienteMapper<ClienteDto>());
	}

	@Override
	public ClienteDto getClienteById(Integer idCliente) {
		return jdbcTemplate.queryForObject("SELECT * FROM CLIENTE WHERE ID_CLIENTE = ?", new Object[] {idCliente},
				new ClienteMapper<ClienteDto>());
	}

	@Override
	public Integer insertCliente(ClienteDto cliente) {
		return jdbcTemplate.update("INSERT INTO CLIENTE (ID_CLIENTE, NOMBRE, TELEFONO, EMAIL) VALUES (SEQ_CLIENTE.NEXTVAL,?,?,?)",
				new Object[] {cliente.getNombre(), cliente.getTelefono(), cliente.getEmail()});
	}

	@Override
	public Integer updateCliente(ClienteDto cliente) {
		return jdbcTemplate.update("UPDATE CLIENTE SET NOMBRE = ?, TELEFONO = ?, EMAIL = ? WHERE ID_CLIENTE = ?", 
		new Object[] {cliente.getNombre(), cliente.getTelefono(), cliente.getEmail(), cliente.getIdCliente()});
	}
	
	@Override
	public Integer deleteCliente(Long id) {
		return jdbcTemplate.update("UPDATE CLIENTE SET ACTIVO = 0 WHERE ID_CLIENTE = ?",
				new Object [] {id});
	}

}
