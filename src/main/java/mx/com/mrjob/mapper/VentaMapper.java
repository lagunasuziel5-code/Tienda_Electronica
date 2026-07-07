package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.VentaDto;

public class VentaMapper <T> implements RowMapper<VentaDto> {

	@Override
	public VentaDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		VentaDto objeto = new VentaDto();
		
		objeto.setIdVenta(rs.getLong("ID_VENTA"));
		objeto.setCantidad(rs.getInt("CANTIDAD"));
		objeto.setTotal(rs.getBigDecimal("TOTAL"));
		objeto.setIdCliente(rs.getLong("ID_CLIENTE"));
		objeto.setIdEmpleado(rs.getLong("ID_EMPLEADO"));
		objeto.setIdComputadora(rs.getLong("ID_COMPUTADORA"));
		objeto.setActivo(rs.getInt("ACTIVO"));
		objeto.setFechaVenta(rs.getDate("FECHA_VENTA").toLocalDate());
		
		return objeto;
	}

}
