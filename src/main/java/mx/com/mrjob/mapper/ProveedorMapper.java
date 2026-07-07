package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.ProveedorDto;

public class ProveedorMapper <T> implements RowMapper<ProveedorDto> {

	@Override
	public ProveedorDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		ProveedorDto objeto = new ProveedorDto();
		
		objeto.setIdProveedor(rs.getLong("ID_PROVEEDOR"));
		objeto.setNombreProveedor(rs.getString("NOMBRE_PROVEEDOR"));
		objeto.setTelefono(rs.getString("TELEFONO"));
		objeto.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
		objeto.setActivo(rs.getInt("ACTIVO"));
		
		
		return objeto;
	}

}
