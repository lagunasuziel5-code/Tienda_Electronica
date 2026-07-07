package mx.com.mrjob.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import mx.com.mrjob.dto.VentaDto;
import mx.com.mrjob.mapper.VentaMapper;

@Repository
public class VentaRepositoryImpl implements VentaRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<VentaDto> getVenta() {
			return jdbcTemplate.query("SELECT * FROM VENTA WHERE ACTIVO = 1", new VentaMapper<VentaDto>());
	}

	@Override
	public VentaDto getVentaById(Integer idVenta) {
		return jdbcTemplate.queryForObject("SELECT * FROM VENTA WHERE ID_VENTA = ?", new Object[] {idVenta},
				new VentaMapper<VentaDto>());
	}

	@Override
	public Integer insertVenta(VentaDto venta) {
		return jdbcTemplate.update("INSERT INTO VENTA (ID_VENTA, CANTIDAD, TOTAL, ID_CLIENTE, ID_EMPLEADO, ID_COMPUTADORA) VALUES (SEQ_VENTA.NEXTVAL,?,?,?,?,?)", 
				new Object[] {venta.getCantidad(), venta.getTotal(), venta.getIdCliente(), venta.getIdEmpleado(), venta.getIdComputadora()});
	}

	@Override
	public Integer updateVenta(VentaDto venta) {
		return jdbcTemplate.update("UPDATE VENTA SET CANTIDAD = ?, TOTAL = ?, ID_CLIENTE = ?, ID_EMPLEADO = ?, ID_COMPUTADORA = ? WHERE ID_VENTA = ?", 
				new Object[] {venta.getCantidad(), venta.getTotal(), venta.getIdCliente(), venta.getIdEmpleado(), venta.getIdComputadora(), venta.getIdVenta()});
	}

	@Override
	public Integer deleteVenta(Long id) {
		return jdbcTemplate.update("UPDATE VENTA SET ACTIVO = 0 WHERE ID_VENTA = ?",
				new Object [] {id});
	}

	@Override
	public Integer existeCliente(Long idCliente) {
		return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM CLIENTE WHERE ID_CLIENTE = ?",
				Integer.class,
				idCliente
				);
	}

	@Override
	public Integer existeEmpleado(Long idEmpleado) {
		return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM EMPLEADO WHERE ID_EMPLEADO = ?",
				Integer.class,
				idEmpleado
				);
	}

	@Override
	public Integer existeComputadora(Long idComputadora) {
		return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM COMPUTADORA WHERE ID_COMPUTADORA = ?",
				Integer.class,
				idComputadora
				);
	}

}
