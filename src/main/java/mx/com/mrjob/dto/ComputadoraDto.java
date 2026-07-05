package mx.com.mrjob.dto;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;

public class ComputadoraDto {
	private Long idComputadora;
	private String marca;
	private String modelo;
	private String procesador;
	private String ram;
	private BigDecimal precio;
	private int stock;
	private Long idProveedor;
	private int activo;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private LocalDate fechaRegistro;
	
	public ComputadoraDto() {
		super();
	}

	public ComputadoraDto(Long idComputadora, String marca, String modelo, String procesador, String ram,
			BigDecimal precio, int stock, Long idProveedor, int activo, LocalDate fechaRegistro) {
		super();
		this.idComputadora = idComputadora;
		this.marca = marca;
		this.modelo = modelo;
		this.procesador = procesador;
		this.ram = ram;
		this.precio = precio;
		this.stock = stock;
		this.idProveedor = idProveedor;
		this.activo = activo;
		this.fechaRegistro = fechaRegistro;
	}

	public Long getIdComputadora() {
		return idComputadora;
	}

	public void setIdComputadora(Long idComputadora) {
		this.idComputadora = idComputadora;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getProcesador() {
		return procesador;
	}

	public void setProcesador(String procesador) {
		this.procesador = procesador;
	}

	public String getRam() {
		return ram;
	}

	public void setRam(String ram) {
		this.ram = ram;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public Long getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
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
		return "ComputadoraDto [idComputadora=" + idComputadora + ", marca=" + marca + ", modelo=" + modelo
				+ ", procesador=" + procesador + ", ram=" + ram + ", precio=" + precio + ", stock=" + stock
				+ ", idProveedor=" + idProveedor + ", activo=" + activo + ", fechaRegistro=" + fechaRegistro + "]";
	}
	

}

