package mx.com.mrjob.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class VentaDto {
	
	private Long idVenta;
	private int cantidad;
	private BigDecimal total;
	private Long idCliente;
	private Long idEmpleado;
	private Long idComputadora;
	private int activo;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private LocalDate fechaVenta;
	
	public VentaDto() {
		super();
	}

	public VentaDto(Long idVenta, int cantidad, BigDecimal total, Long idCliente, Long idEmpleado, Long idComputadora,
			int activo, LocalDate fechaVenta) {
		super();
		this.idVenta = idVenta;
		this.cantidad = cantidad;
		this.total = total;
		this.idCliente = idCliente;
		this.idEmpleado = idEmpleado;
		this.idComputadora = idComputadora;
		this.activo = activo;
		this.fechaVenta = fechaVenta;
	}

	public Long getIdVenta() {
		return idVenta;
	}

	public void setIdVenta(Long idVenta) {
		this.idVenta = idVenta;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public Long getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(Long idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public Long getIdComputadora() {
		return idComputadora;
	}

	public void setIdComputadora(Long idComputadora) {
		this.idComputadora = idComputadora;
	}

	public int getActivo() {
		return activo;
	}

	public void setActivo(int activo) {
		this.activo = activo;
	}

	public LocalDate getFechaVenta() {
		return fechaVenta;
	}

	public void setFechaVenta(LocalDate fechaVenta) {
		this.fechaVenta = fechaVenta;
	}

	@Override
	public String toString() {
		return "VentaDto [idVenta=" + idVenta + ", cantidad=" + cantidad + ", total=" + total + ", idCliente="
				+ idCliente + ", idEmpleado=" + idEmpleado + ", idComputadora=" + idComputadora + ", activo=" + activo
				+ ", fechaVenta=" + fechaVenta + "]";
	}
	
	

}
