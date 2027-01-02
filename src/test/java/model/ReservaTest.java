package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReservaTest {
	private LocalDate fecha = LocalDate.of(2027, 3, 10);
	private LocalDateTime inicio = LocalDateTime.of(2027, 3, 10, 10, 30);
	private LocalDateTime fin = LocalDateTime.of(2027, 3, 10, 12, 0);
	private Cliente cliente;
	private Pista pista;
	private Reserva reserva;
	private Material pala;
	private Material pelotas;

	@BeforeEach
	void setUp() {
		cliente = new Cliente("ana", "Ana", "López", "ana@club.es", "600000000", "hash");
		pista = new Pista("Pádel 1", Deporte.PADEL, Superficie.CUBIERTA, 20);
		reserva = new Reserva(cliente, pista, fecha, new Franja(630));
		pala = new Material(1, "Pala", Deporte.PADEL, 3.5, 10, 2, EstadoMaterial.ACTIVO);
		pelotas = new Material(2, "Pelotas", Deporte.PADEL, 1.25, 10, 2, EstadoMaterial.ACTIVO);
	}

	@Test
	void testReservaNueva() {
		assertEquals(EstadoReserva.ACTIVA, reserva.getEstado());
		assertTrue(reserva.getLineas().isEmpty());
	}

	@Test
	void testCancelable24Horas() {
		LocalDateTime limite = inicio.minusHours(24);
		assertTrue(reserva.esCancelable(limite.minusSeconds(1)));
		assertTrue(reserva.esCancelable(limite));
		assertFalse(reserva.esCancelable(limite.plusSeconds(1)));
		assertFalse(reserva.esCancelable(inicio.plusMinutes(1)));
	}

	@Test
	void testNoCancelableSiNoEstaActiva() {
		Reserva finalizada = new Reserva(1, "R1", cliente, pista, fecha, new Franja(630), EstadoReserva.FINALIZADA,
				inicio.minusDays(5), new ArrayList<>());
		assertFalse(finalizada.esCancelable(inicio.minusDays(3)));

		reserva.cancelar();
		assertFalse(reserva.esCancelable(inicio.minusDays(3)));
	}

	@Test
	void testCancelar() {
		reserva.agregarLinea(pala, 2);
		reserva.cancelar();
		assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());
		assertEquals(cliente, reserva.getCliente());
		assertEquals(pista, reserva.getPista());
		assertEquals(fecha, reserva.getFecha());
		assertEquals(1, reserva.getLineas().size());
	}

	@Test
	void testEstadoActual() {
		assertEquals(EstadoReserva.ACTIVA, reserva.getEstadoActual(fin.minusMinutes(1)));
		assertEquals(EstadoReserva.FINALIZADA, reserva.getEstadoActual(fin.plusMinutes(1)));
		assertEquals(EstadoReserva.ACTIVA, reserva.getEstado());

		reserva.cancelar();
		assertEquals(EstadoReserva.CANCELADA, reserva.getEstadoActual(fin.plusDays(1)));
	}

	@Test
	void testEsFutura() {
		assertTrue(reserva.esFutura(inicio.minusMinutes(1)));
		assertFalse(reserva.esFutura(inicio));
		assertFalse(reserva.esFutura(inicio.plusMinutes(1)));
	}

	@Test
	void testPrecioTotal() {
		assertEquals(20, reserva.calcularPrecioTotal(), 0.001);
		reserva.agregarLinea(pala, 2);
		reserva.agregarLinea(pelotas, 4);
		assertEquals(32, reserva.calcularPrecioTotal(), 0.001);
	}

	@Test
	void testQuitarLinea() {
		reserva.agregarLinea(pala, 2);
		reserva.agregarLinea(pelotas, 4);
		reserva.quitarLinea(pala);
		assertEquals(1, reserva.getLineas().size());
		assertEquals(pelotas, reserva.getLineas().get(0).getMaterial());
		assertEquals(25, reserva.calcularPrecioTotal(), 0.001);
	}
}
