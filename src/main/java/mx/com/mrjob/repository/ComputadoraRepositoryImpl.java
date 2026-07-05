package mx.com.mrjob.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import mx.com.mrjob.dto.ComputadoraDto;
import mx.com.mrjob.mapper.ComputadoraMapper;


//Para consultas a base de datos

//Aqui no hay validaciones, ni nada que no sean consultas a bd
@Repository
public class ComputadoraRepositoryImpl implements ComputadoraRepository{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public List<ComputadoraDto> getComputadora() {
		return jdbcTemplate.query("SELECT * FROM COMPUTADORA WHERE ACTIVO = 1", new ComputadoraMapper<ComputadoraDto>());
	}
	
	@Override
	public ComputadoraDto getComputadoraById(Integer idComputadora) {
		return jdbcTemplate.queryForObject("SELECT * FROM COMPUTADORA WHERE ID_COMPUTADORA = ?", new Object[] {idComputadora},
				new ComputadoraMapper<ComputadoraDto>());
	}

	@Override
	public Integer insertComputadora(ComputadoraDto computadora) {
		return jdbcTemplate.update("INSERT INTO COMPUTADORA (ID_COMPUTADORA, MARCA, MODELO, PROCESADOR, RAM, PRECIO, STOCK, ID_PROVEEDOR) VALUES (SEQ_COMPUTADORA.NEXTVAL,?,?,?,?,?,?,?)", 
				new Object[] {computadora.getMarca(), computadora.getModelo(), computadora.getProcesador(), computadora.getRam(), computadora.getPrecio(), 
						computadora.getStock(), computadora.getIdProveedor()});
	}
	
	public Integer existeProveedor(Long idProveedor) {
		return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM PROVEEDOR WHERE ID_PROVEEDOR = ?",
				Integer.class,
				idProveedor
				);
	}

	@Override
	public Integer updateComputadora(ComputadoraDto computadora) {
		return jdbcTemplate.update("UPDATE COMPUTADORA SET MARCA = ?, MODELO = ?, PROCESADOR = ?, RAM = ?, PRECIO = ?, STOCK = ?, ID_PROVEEDOR = ? WHERE ID_COMPUTADORA = ?", 
				new Object[] {computadora.getMarca(), computadora.getModelo(), computadora.getProcesador(), computadora.getRam(), computadora.getPrecio(), 
						computadora.getStock(), computadora.getIdProveedor(), computadora.getIdComputadora()});
	}

	@Override
	public Integer deleteComputadora(Long id) {
		return jdbcTemplate.update("UPDATE COMPUTADORA SET ACTIVO = 0 WHERE ID_COMPUTADORA = ?", 
				new Object[] {id}  );
	}

}
