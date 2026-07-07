package mx.com.mrjob.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ProveedorDto {
	private Long idProveedor;
	private String nombreProveedor;
	private String telefono;
	private int activo;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private LocalDate fechaRegistro;
	
	
	public ProveedorDto() {
		super();
	}


	public ProveedorDto(Long idProveedor, String nombreProveedor, String telefono, int activo,
			LocalDate fechaRegistro) {
		super();
		this.idProveedor = idProveedor;
		this.nombreProveedor = nombreProveedor;
		this.telefono = telefono;
		this.activo = activo;
		this.fechaRegistro = fechaRegistro;
	}


	public Long getIdProveedor() {
		return idProveedor;
	}


	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}


	public String getNombreProveedor() {
		return nombreProveedor;
	}


	public void setNombreProveedor(String nombreProveedor) {
		this.nombreProveedor = nombreProveedor;
	}


	public String getTelefono() {
		return telefono;
	}


	public void setTelefono(String telefono) {
		this.telefono = telefono;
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
		return "ProveedorDto [idProveedor=" + idProveedor + ", nombreProveedor=" + nombreProveedor + ", telefono="
				+ telefono + ", activo=" + activo + ", fechaRegistro=" + fechaRegistro + "]";
	}
	
	

}
