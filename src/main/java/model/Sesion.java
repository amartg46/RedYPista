package model;

import java.time.LocalDateTime;

public class Sesion {
	private static final int MAX_INACTIVIDAD = 30; // minutos

	private Usuario usuario;
	private LocalDateTime inicio;
	private LocalDateTime ultimaActividad;

	public Sesion(Usuario usuario) {
		this.usuario = usuario;
		this.inicio = LocalDateTime.now();
		this.ultimaActividad = inicio;
	}

	public boolean caducada(LocalDateTime ahora) {
		LocalDateTime limite = ultimaActividad.plusMinutes(MAX_INACTIVIDAD);
		return !ahora.isBefore(limite);
	}

	public void renovar() { //contador a cero
		ultimaActividad = LocalDateTime.now();
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public LocalDateTime getInicio() {
		return inicio;
	}

	public LocalDateTime getUltimaActividad() {
		return ultimaActividad;
	}
}
