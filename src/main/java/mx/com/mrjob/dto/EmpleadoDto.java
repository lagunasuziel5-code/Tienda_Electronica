package mx.com.mrjob.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class EmpleadoDto {
	private Long idEmpleado;
	private String nombre;
	private int edad;
	private String sexo;
	private BigDecimal salario;
	private String puesto;
	private int activo;
	private String fechaContratacion;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate fechaRegistro;
	
	public EmpleadoDto() {
		super();
	}

	public EmpleadoDto(Long idEmpleado, String nombre, int edad, String sexo, BigDecimal salario, String puesto,
			int activo, String fechaContratacion, LocalDate fechaRegistro) {
		super();
		this.idEmpleado = idEmpleado;
		this.nombre = nombre;
		this.edad = edad;
		this.sexo = sexo;
		this.salario = salario;
		this.puesto = puesto;
		this.activo = activo;
		this.fechaContratacion = fechaContratacion;
		this.fechaRegistro = fechaRegistro;
	}

	public Long getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(Long idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public BigDecimal getSalario() {
		return salario;
	}

	public void setSalario(BigDecimal salario) {
		this.salario = salario;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public int getActivo() {
		return activo;
	}

	public void setActivo(int activo) {
		this.activo = activo;
	}

	public String getFechaContratacion() {
		return fechaContratacion;
	}

	public void setFechaContratacion(String fechaContratacion) {
		this.fechaContratacion = fechaContratacion;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	@Override
	public String toString() {
		return "EmpleadoDto [idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", edad=" + edad + ", sexo=" + sexo
				+ ", salario=" + salario + ", puesto=" + puesto + ", activo=" + activo + ", fechaContratacion="
				+ fechaContratacion + ", fechaRegistro=" + fechaRegistro + "]";
	}
	
	
}
