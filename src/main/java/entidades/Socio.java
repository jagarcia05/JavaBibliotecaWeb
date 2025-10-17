package entidades;

public class Socio {
private int idSocio;
private String email ;
private String nombre;
private String direccion;
private int version;
private String password;
private String telefono;

public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public Socio() {
    super();
}

public int getIdSocio() {
	return idSocio;
}
public void setIdSocio(int idSocio) {
	this.idSocio = idSocio;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getNombre() {
	return nombre;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public String getDireccion() {
	return direccion;
}
public void setDireccion(String direccion) {
	this.direccion = direccion;
}
public int getVersion() {
	return version;
}
public void setVersion(int version) {
	this.version = version;
}

public String getTelefono() {
	return telefono;
}
public void setTelefono(String telefono) {
	this.telefono = telefono;
}
@Override
public String toString() {
	return "Socio [idSocio=" + idSocio + ", email=" + email + ", nombre=" + nombre + ", direccion=" + direccion
			+ ", version=" + version + "]";
}



}
