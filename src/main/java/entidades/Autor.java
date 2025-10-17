package entidades;

import java.sql.Date;
import java.text.SimpleDateFormat;

public class Autor {
	private int idAutor;
	private String nombre;
	private Date fechaNacimiento;
	
	
	
	public Autor() {
		super();
	}
	
	public Autor(int idAutor, String nombre, Date fechaNacimiento) {
		super();
		this.idAutor = idAutor;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
	}

	public int getIdAutor() {
		return idAutor;
	}
	public void setIdAutor(int idAutor) {
		this.idAutor = idAutor;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
 //añadimos un metodo que formate la fecha
	public String getFechaNaciemientoFormateada() {
		SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
		return formato.format(fechaNacimiento);
		
	}
	@Override
	public String toString() {
		return "Autor [idAutor=" + idAutor + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + "]";
	}

	

}
