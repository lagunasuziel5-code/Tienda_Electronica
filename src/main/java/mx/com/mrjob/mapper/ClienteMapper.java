package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.ClienteDto;

public class ClienteMapper<T> implements RowMapper<ClienteDto> {

	@Override
	public ClienteDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		ClienteDto objeto = new ClienteDto();

		objeto.setIdCliente(rs.getLong("ID_CLIENTE"));
		objeto.setNombre(rs.getString("NOMBRE"));
		objeto.setTelefono(rs.getString("TELEFONO"));
		objeto.setEmail(rs.getString("EMAIL"));
		objeto.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
		objeto.setActivo(rs.getInt("ACTIVO"));

		return objeto;
	}
}