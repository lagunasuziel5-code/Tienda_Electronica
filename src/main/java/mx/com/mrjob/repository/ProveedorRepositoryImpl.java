package mx.com.mrjob.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.com.mrjob.dto.ProveedorDto;
import mx.com.mrjob.mapper.ProveedorMapper;

@Repository
public class ProveedorRepositoryImpl implements ProveedorRepository{
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ProveedorDto> getProveedor() {
		return jdbcTemplate.query("SELECT * FROM PROVEEDOR WHERE ACTIVO = 1", new ProveedorMapper<ProveedorDto>());
	}

	@Override
	public ProveedorDto getProveedorById(Integer idProveedor) {
		return jdbcTemplate.queryForObject("SELECT * FROM PROVEEDOR WHERE ID_PROVEEDOR = ?", new Object[] {idProveedor},
				new ProveedorMapper<ProveedorDto>());
	}

	@Override
	public Integer insertProveedor(ProveedorDto proveedor) {
		return jdbcTemplate.update("INSERT INTO PROVEEDOR (ID_PROVEEDOR, NOMBRE_PROVEEDOR, TELEFONO ) VALUES (SEQ_PROVEEDOR.NEXTVAL,?,?)",
				new Object[] {proveedor.getNombreProveedor(), proveedor.getTelefono()});
	}

	@Override
	public Integer updateProveedor(ProveedorDto proveedor) {
		return jdbcTemplate.update("UPDATE PROVEEDOR SET NOMBRE_PROVEEDOR = ?, TELEFONO = ? WHERE ID_PROVEEDOR = ?", 
				new Object[] {proveedor.getNombreProveedor(), proveedor.getTelefono(),  proveedor.getIdProveedor()});
	}

	@Override
	public Integer deleteProveedor(Long id) {
		return jdbcTemplate.update("UPDATE PROVEEDOR SET ACTIVO = 0 WHERE ID_PROVEEDOR = ?",
				new Object [] {id});
	}

}
