package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.EmpleadoDto;

public class EmpleadoMapper <T> implements RowMapper<EmpleadoDto> {

	@Override
	public EmpleadoDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		EmpleadoDto objeto = new EmpleadoDto();

		objeto.setIdEmpleado(rs.getLong("ID_EMPLEADO"));
		objeto.setNombre(rs.getString("NOMBRE"));
		objeto.setEdad(rs.getInt("EDAD"));
		objeto.setSexo(rs.getString("SEXO"));
		objeto.setSalario(rs.getBigDecimal("SALARIO"));
		objeto.setPuesto(rs.getString("PUESTO"));
		objeto.setFechaContratacion(rs.getString("FECHA_CONTRATACION"));
		objeto.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
		objeto.setActivo(rs.getInt("ACTIVO"));
		
		return objeto;
	}

}
