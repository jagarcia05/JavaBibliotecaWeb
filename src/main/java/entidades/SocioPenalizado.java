package entidades;

import java.sql.Date;

public class SocioPenalizado {
	private int idsocio;
	private Date limitepenalizacion;
	
	public SocioPenalizado() {
		super();
	}

	public int getIdsocio() {
		return idsocio;
	}

	public void setIdsocio(int idsocio) {
		this.idsocio = idsocio;
	}

	public Date getLimitepenalizacion() {
		return limitepenalizacion;
	}

	public void setLimitepenalizacion(Date limitepenalizacion) {
		this.limitepenalizacion = limitepenalizacion;
	}

	@Override
	public String toString() {
		return "SocioPenalizado [idsocio=" + idsocio + ", limitepenalizacion=" + limitepenalizacion + "]";
	}
	

}
