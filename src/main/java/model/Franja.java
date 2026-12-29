package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Franja {
	// minutos desde las 00:00  por ejemplo las 9:00 son 540
	private int inicio;
	private int fin;

	public Franja(int inicio) {
		this.inicio = inicio;
		this.fin = inicio + 90;
	}

	public static List<Franja> todas() {
		List<Franja> franjas = new ArrayList<>();
		for (int i = 0; i < 9; i++) {
			franjas.add(new Franja(540 + i * 90));
		}
		return franjas;
	}

	public LocalDateTime inicioEn(LocalDate fecha) {
		return fecha.atTime(inicio / 60, inicio % 60);
	}

	public LocalDateTime finEn(LocalDate fecha) {
		return fecha.atTime(fin / 60, fin % 60);
	}

	public int getInicio() {
		return inicio;
	}

	public int getFin() {
		return fin;
	}

	@Override
	public String toString() {
		return String.format("%d:%02d - %d:%02d", inicio / 60, inicio % 60, fin / 60, fin % 60);
	}
}
