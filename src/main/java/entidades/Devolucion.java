package entidades;

import java.sql.Date;

public class Devolucion {
	
	private int idejemplar;
	private int Idsocio;
	private Date fechadevolucion;
	private Date Prestamo;
	public Devolucion() {
		super();
	}
	public int getIdejemplar() {
		return idejemplar;
	}
	public void setIdejemplar(int idejemplar) {
		this.idejemplar = idejemplar;
	}
	public int getIdsocio() {
		return Idsocio;
	}
	public void setIdsocio(int idsocio) {
		Idsocio = idsocio;
	}
	public Date getFechadevolucion() {
		return fechadevolucion;
	}
	public void setFechadevolucion(Date fechadevolucion) {
		this.fechadevolucion = fechadevolucion;
	}
	public Date getPrestamo() {
		return Prestamo;
	}
	public void setPrestamo(Date prestamo) {
		Prestamo = prestamo;
	}
	@Override
	public String toString() {
		return "Devolucion [idejemplar=" + idejemplar + ", Idsocio=" + Idsocio + ", fechadevolucion=" + fechadevolucion
				+ ", Prestamo=" + Prestamo + "]";
	}
	
	

}
