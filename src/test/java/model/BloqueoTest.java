package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BloqueoTest {
	private Pista pista;
	private Bloqueo bloqueo;

	@BeforeEach
	void setUp() {
		pista = new Pista("Tenis 1", Deporte.TENIS, Superficie.DESCUBIERTA, 15);
		bloqueo = new Bloqueo(pista, dia(10), dia(12), "Cambio de red");
	}

	private LocalDate dia(int dia) {
		return LocalDate.of(2027, 3, dia);
	}

	@Test
	void testCubre() {
		assertFalse(bloqueo.cubre(dia(9)));
		assertTrue(bloqueo.cubre(dia(10)));
		assertTrue(bloqueo.cubre(dia(11)));
		assertTrue(bloqueo.cubre(dia(12)));
		assertFalse(bloqueo.cubre(dia(13)));
	}

	@Test
	void testCubreUnSoloDia() {
		Bloqueo unDia = new Bloqueo(pista, dia(10), dia(10), "Limpieza");
		assertFalse(unDia.cubre(dia(9)));
		assertTrue(unDia.cubre(dia(10)));
		assertFalse(unDia.cubre(dia(11)));
	}

	@Test
	void testSolapaCon() {
		assertFalse(bloqueo.solapaCon(dia(1), dia(9)));
		assertTrue(bloqueo.solapaCon(dia(1), dia(10)));
		assertTrue(bloqueo.solapaCon(dia(11), dia(11)));
		assertTrue(bloqueo.solapaCon(dia(1), dia(31)));
		assertTrue(bloqueo.solapaCon(dia(12), dia(20)));
		assertFalse(bloqueo.solapaCon(dia(13), dia(20)));
	}

	@Test
	void testLevantar() {
		pista.agregarBloqueo(bloqueo);
		assertTrue(pista.estaBloqueada(dia(11)));
		bloqueo.levantar();
		assertTrue(bloqueo.isLevantado());
		assertFalse(bloqueo.cubre(dia(11)));
		assertFalse(bloqueo.solapaCon(dia(11), dia(11)));
		assertFalse(pista.estaBloqueada(dia(11)));
	}
}
