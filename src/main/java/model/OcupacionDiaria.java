package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OcupacionDiaria {
	private LocalDate fecha;
	private List<CeldaOcupacion> celdas;

	public OcupacionDiaria(LocalDate fecha, List<Pista> pistas, List<Reserva> reservas, List<Bloqueo> bloqueos) {
		this.fecha = fecha;
		this.celdas = new ArrayList<>();
		for (Pista pista : pistas) {
			for (Franja franja : Franja.todas()) {
				celdas.add(crearCelda(pista, franja, reservas, bloqueos));
			}
		}
	}

	private CeldaOcupacion crearCelda(Pista pista, Franja franja, List<Reserva> reservas, List<Bloqueo> bloqueos) {
		for (Bloqueo b : bloqueos) {
			if (b.getPista().getId() == pista.getId() && b.cubre(fecha)) {
				return new CeldaOcupacion(pista, franja, EstadoFranja.BLOQUEADA, "");
			}
		}
		for (Reserva r : reservas) {
			if (r.getPista().getId() == pista.getId() && r.getFecha().equals(fecha)
					&& r.getFranja().getInicio() == franja.getInicio()
					&& r.getEstado() != EstadoReserva.CANCELADA) {
				String nombre = r.getCliente().getNombre() + " " + r.getCliente().getApellidos();
				return new CeldaOcupacion(pista, franja, EstadoFranja.RESERVADA, nombre);
			}
		}
		return new CeldaOcupacion(pista, franja, EstadoFranja.LIBRE, "");
	}

	// franjas reservadas entre todas las franjas del dia
	public double getPorcentajeOcupacion() {
		if (celdas.isEmpty()) {
			return 0;
		}
		int reservadas = 0;
		for (CeldaOcupacion celda : celdas) {
			if (celda.getEstado() == EstadoFranja.RESERVADA) {
				reservadas++;
			}
		}
		return reservadas * 100.0 / celdas.size();
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public List<CeldaOcupacion> getCeldas() {
		return celdas;
	}
}
