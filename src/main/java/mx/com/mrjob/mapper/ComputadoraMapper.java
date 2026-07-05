package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.ComputadoraDto;

//Clase encargada de convertir los registros obtenidos
//de la base de datos en objetos PacientesDto.

	public class ComputadoraMapper<T> implements RowMapper<ComputadoraDto>{
		
		// Este método se ejecuta por cada registro obtenido
		// de la consulta SQL.
	    public ComputadoraDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		
	    	// Se crea un objeto ComputadoraDto
	    	ComputadoraDto objeto = new ComputadoraDto();

	    	// Se asignan los valores de la base de datos al DTO
		objeto.setIdComputadora(rs.getLong("ID_COMPUTADORA"));
		objeto.setMarca(rs.getString("MARCA"));
		objeto.setModelo(rs.getString("MODELO"));
		objeto.setProcesador(rs.getString("PROCESADOR"));
		objeto.setRam(rs.getString("RAM"));
		objeto.setPrecio(rs.getBigDecimal("PRECIO"));
		objeto.setStock(rs.getInt("STOCK"));
		objeto.setIdProveedor(rs.getLong("ID_PROVEEDOR"));
		objeto.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
		objeto.setActivo(rs.getInt("ACTIVO"));
       
		// Se devuelve el objeto lleno con la información
		return objeto;
	}
}
