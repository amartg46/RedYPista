package model;


public class CeldaOcupacion {
	private Pista pista;
	private Franja franja;
	private EstadoFranja estado;
	private String nombreCliente;

	public CeldaOcupacion(Pista pista, Franja franja, EstadoFranja estado, String nombreCliente) {
		this.pista = pista;
		this.franja = franja;
		this.estado = estado;
		this.nombreCliente = nombreCliente;
	}

	public Pista getPista() {
		return pista;
	}

	public Franja getFranja() {
		return franja;
	}

	public EstadoFranja getEstado() {
		return estado;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}
}
