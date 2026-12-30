package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.observer.Observer;


public class Pista {
	private int id;
	private String nombre;
	private Deporte deporte;
	private Superficie superficie;
	private double precioFranja;
	private EstadoPista estado;
	private List<Bloqueo> bloqueos = new ArrayList<>();
	private List<Observer> observadores = new ArrayList<>();

	
	public Pista(String nombre, Deporte deporte, Superficie superficie, double precioFranja) {
		this.nombre = nombre;
		this.deporte = deporte;
		this.superficie = superficie;
		this.precioFranja = precioFranja;
		this.estado = EstadoPista.ACTIVA;
	}

	//para la base de datos 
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

	public void suscribir(Observer observador) {
		observadores.add(observador);
	}

	// por cada reserva cancelada por baja o bloqueo
	public void notificar(Reserva reserva) {
		for (Observer o : observadores) {
			o.actualizar("RESERVA_CANCELADA", reserva);
		}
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
