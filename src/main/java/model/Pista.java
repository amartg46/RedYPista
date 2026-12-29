package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Pista {
	private int id;
	private String nombre;
	private Deporte deporte;
	private Superficie superficie;
	private double precioFranja;
	private EstadoPista estado;
	private List<Bloqueo> bloqueos = new ArrayList<>();

	
	public Pista(String nombre, Deporte deporte, Superficie superficie, double precioFranja) {
		this.nombre = nombre;
		this.deporte = deporte;
		this.superficie = superficie;
		this.precioFranja = precioFranja;
		this.estado = EstadoPista.ACTIVA;
	}

	/** pista para la base de datos para identificarla */
	public Pista(int id, String nombre, Deporte deporte, Superficie superficie, double precioFranja,
			EstadoPista estado) {
		this.id = id;
		this.nombre = nombre;
		this.deporte = deporte;
		this.superficie = superficie;
		this.precioFranja = precioFranja;
		this.estado = estado;
	}

	public boolean estaActiva() {
		return estado == EstadoPista.ACTIVA;
	}

	public boolean estaBloqueada(LocalDate fecha) {
		for (Bloqueo bloqueo : bloqueos) {
			if (bloqueo.cubre(fecha)) {
				return true;
			}
		}
		return false;
	}

	public void agregarBloqueo(Bloqueo bloqueo) {
		bloqueos.add(bloqueo);
	}

	public void darDeBaja() {
		estado = EstadoPista.BAJA;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public Deporte getDeporte() {
		return deporte;
	}

	public Superficie getSuperficie() {
		return superficie;
	}

	public double getPrecioFranja() {
		return precioFranja;
	}

	public EstadoPista getEstado() {
		return estado;
	}

	public List<Bloqueo> getBloqueos() {
		return bloqueos;
	}
}
