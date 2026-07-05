package mx.com.mrjob.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ClienteDto {
	private Long idCliente;
	private String nombre;
	private String telefono;
	private String email;
	private int activo;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private LocalDate fechaRegistro;
	
	
	public ClienteDto() {
		super();
	}

	public ClienteDto(Long idCliente, String nombre, String telefono, String email, int activo,
			LocalDate fechaRegistro) {
		super();
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.telefono = telefono;
		this.email = email;
		this.activo = activo;
		this.fechaRegistro = fechaRegistro;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getActivo() {
		return activo;
	}

	public void setActivo(int activo) {
		this.activo = activo;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	@Override
	public String toString() {
		return "ClienteDto [idCliente=" + idCliente + ", nombre=" + nombre + ", telefono=" + telefono + ", email="
				+ email + ", activo=" + activo + ", fechaRegistro=" + fechaRegistro + "]";
	}
	
}
