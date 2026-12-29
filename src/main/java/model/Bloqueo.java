package model;

import java.time.LocalDate;


public class Bloqueo {
	private int id;
	private Pista pista;
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private String motivo;
	private boolean levantado;


	public Bloqueo(Pista pista, LocalDate fechaInicio, LocalDate fechaFin, String motivo) {
		this.pista = pista;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.motivo = motivo;
		this.levantado = false;
	}

	/** Creamos 2 constructores para crear y otro con id para la base de datos que la lea el DAO */
	public Bloqueo(int id, Pista pista, LocalDate fechaInicio, LocalDate fechaFin, String motivo, boolean levantado) {
		this.id = id;
		this.pista = pista;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.motivo = motivo;
		this.levantado = levantado;
	}

	public boolean cubre(LocalDate fecha) { //si el dia esta bloqueado
		if (levantado) {
			return false;
		}
		return !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFin);
	}

	public boolean solapaCon(LocalDate inicio, LocalDate fin) { //si coincide con otro horario
		if (levantado) {
			return false; 
		}
		return !fin.isBefore(fechaInicio) && !inicio.isAfter(fechaFin);
	}

	public void levantar() {
		levantado = true;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Pista getPista() {
		return pista;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public String getMotivo() {
		return motivo;
	}

	public boolean isLevantado() {
		return levantado;
	}
}
