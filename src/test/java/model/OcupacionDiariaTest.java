package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OcupacionDiariaTest {
	private LocalDate fecha = LocalDate.of(2027, 3, 10);
	private Pista padel;
	private Pista tenis;
	private Cliente cliente;
	private List<Pista> pistas;
	private List<Reserva> reservas;
	private List<Bloqueo> bloqueos;

	@BeforeEach
	void setUp() {
		padel = new Pista(1, "Pádel 1", Deporte.PADEL, Superficie.CUBIERTA, 20, EstadoPista.ACTIVA);
		tenis = new Pista(2, "Tenis 1", Deporte.TENIS, Superficie.DESCUBIERTA, 15, EstadoPista.ACTIVA);
		cliente = new Cliente("ana", "Ana", "López", "ana@club.es", "600000000", "hash");
		pistas = new ArrayList<>();
		pistas.add(padel);
		pistas.add(tenis);
		reservas = new ArrayList<>();
		bloqueos = new ArrayList<>();
	}

	private int contar(OcupacionDiaria ocupacion, EstadoFranja estado) {
		int total = 0;
		for (CeldaOcupacion celda : ocupacion.getCeldas()) {
			if (celda.getEstado() == estado) {
				total++;
			}
		}
		return total;
	}

	@Test
	void testFranjas() {
		pistas.remove(tenis);
		List<CeldaOcupacion> celdas = new OcupacionDiaria(fecha, pistas, reservas, bloqueos).getCeldas();
		assertEquals(9, celdas.size());
		for (int i = 0; i < 9; i++) {
			assertEquals(540 + i * 90, celdas.get(i).getFranja().getInicio());
		}
		assertEquals("9:00 - 10:30", celdas.get(0).getFranja().toString());
		assertEquals("21:00 - 22:30", celdas.get(8).getFranja().toString());
	}

	@Test
	void testTodoLibre() {
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertEquals(18, contar(ocupacion, EstadoFranja.LIBRE));
		assertEquals(0, ocupacion.getPorcentajeOcupacion(), 0.001);
	}

	@Test
	void testReservada() {
		reservas.add(new Reserva(cliente, padel, fecha, new Franja(630)));
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		CeldaOcupacion celda = ocupacion.getCeldas().get(1);
		assertEquals(padel, celda.getPista());
		assertEquals(EstadoFranja.RESERVADA, celda.getEstado());
		assertEquals("Ana López", celda.getNombreCliente());
		assertEquals(1, contar(ocupacion, EstadoFranja.RESERVADA));
		assertEquals("", ocupacion.getCeldas().get(10).getNombreCliente());
	}

	@Test
	void testReservaCancelada() {
		Reserva reserva = new Reserva(cliente, padel, fecha, new Franja(630));
		reserva.cancelar();
		reservas.add(reserva);
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertEquals(18, contar(ocupacion, EstadoFranja.LIBRE));
		assertEquals(0, ocupacion.getPorcentajeOcupacion(), 0.001);
	}

	@Test
	void testReservaDeOtroDia() {
		reservas.add(new Reserva(cliente, padel, fecha.plusDays(1), new Franja(630)));
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertEquals(0, contar(ocupacion, EstadoFranja.RESERVADA));
	}

	@Test
	void testBloqueada() {
		bloqueos.add(new Bloqueo(padel, fecha, fecha, "Limpieza"));
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		for (CeldaOcupacion celda : ocupacion.getCeldas()) {
			if (celda.getPista() == padel) {
				assertEquals(EstadoFranja.BLOQUEADA, celda.getEstado());
			} else {
				assertEquals(EstadoFranja.LIBRE, celda.getEstado());
			}
		}
	}

	@Test
	void testBloqueosQueNoCuentan() {
		Bloqueo levantado = new Bloqueo(padel, fecha, fecha, "Limpieza");
		levantado.levantar();
		bloqueos.add(levantado);
		bloqueos.add(new Bloqueo(tenis, fecha.plusDays(1), fecha.plusDays(2), "Red"));
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertEquals(0, contar(ocupacion, EstadoFranja.BLOQUEADA));
	}

	@Test
	void testPorcentaje() {
		reservas.add(new Reserva(cliente, padel, fecha, new Franja(540)));
		reservas.add(new Reserva(cliente, padel, fecha, new Franja(630)));
		reservas.add(new Reserva(cliente, tenis, fecha, new Franja(1260)));
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertEquals(16.667, ocupacion.getPorcentajeOcupacion(), 0.001);
	}

	@Test
	void testSinPistas() {
		pistas.clear();
		OcupacionDiaria ocupacion = new OcupacionDiaria(fecha, pistas, reservas, bloqueos);
		assertTrue(ocupacion.getCeldas().isEmpty());
		assertEquals(0, ocupacion.getPorcentajeOcupacion(), 0.001);
	}
}
