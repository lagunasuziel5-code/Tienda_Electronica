package mx.com.mrjob.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import mx.com.mrjob.dto.EmpleadoDto;
import mx.com.mrjob.mapper.EmpleadoMapper;

@Repository
public class EmpleadoRepositoryImpl implements EmpleadoRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<EmpleadoDto> getEmpleado() {
		return jdbcTemplate.query("SELECT * FROM EMPLEADO WHERE ACTIVO = 1", new EmpleadoMapper<EmpleadoDto>());
	}

	@Override
	public EmpleadoDto getEmpleadoById(Integer idEmpleado) {
		return jdbcTemplate.queryForObject("SELECT * FROM EMPLEADO WHERE ID_EMPLEADO = ?", new Object[] { idEmpleado },
				new EmpleadoMapper<EmpleadoDto>());
	}

	@Override
	public Integer insertEmpleado(EmpleadoDto empleado) {
		return jdbcTemplate.update(
				"INSERT INTO EMPLEADO (ID_EMPLEADO, NOMBRE, EDAD, SEXO, SALARIO, PUESTO, FECHA_CONTRATACION) "
						+ "VALUES (SEQ_EMPLEADO.NEXTVAL,?,?,?,?,?,?)",
				new Object[] { empleado.getNombre(), empleado.getEdad(), empleado.getSexo(), empleado.getSalario(),
						empleado.getPuesto(), java.sql.Date.valueOf(empleado.getFechaContratacion())});
	}

	@Override
	public Integer updateEmpleado(EmpleadoDto empleado) {
		return jdbcTemplate.update("UPDATE EMPLEADO SET NOMBRE = ?, EDAD = ?, SEXO = ?, SALARIO = ?, PUESTO = ?, FECHA_CONTRATACION = ? WHERE ID_EMPLEADO = ?", 
				new Object[] {empleado.getNombre(), empleado.getEdad(), empleado.getSexo(), empleado.getSalario(), empleado.getPuesto(),
						java.sql.Date.valueOf(empleado.getFechaContratacion()), empleado.getIdEmpleado()});
	}

	@Override
	public Integer deleteEmpleado(Long id) {
		return jdbcTemplate.update("UPDATE EMPLEADO SET ACTIVO = 0 WHERE ID_EMPLEADO = ?",
				new Object [] {id});
	}

}
