package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Reserva {
	private int id;
	private String codigo;
	private Cliente cliente;
	private Pista pista;
	private LocalDate fecha;
	private Franja franja;
	private EstadoReserva estado;
	private LocalDateTime fechaCreacion;
	private List<LineaAlquiler> lineas;

	public Reserva(Cliente cliente, Pista pista, LocalDate fecha, Franja franja) {
		this.cliente = cliente;
		this.pista = pista;
		this.fecha = fecha;
		this.franja = franja;
		this.estado = EstadoReserva.ACTIVA;
		this.fechaCreacion = LocalDateTime.now();
		this.lineas = new ArrayList<>();
	}

	// para la base de datos
	public Reserva(int id, String codigo, Cliente cliente, Pista pista, LocalDate fecha, Franja franja,
			EstadoReserva estado, LocalDateTime fechaCreacion, List<LineaAlquiler> lineas) {
		this.id = id;
		this.codigo = codigo;
		this.cliente = cliente;
		this.pista = pista;
		this.fecha = fecha;
		this.franja = franja;
		this.estado = estado;
		this.fechaCreacion = fechaCreacion;
		this.lineas = lineas;
	}

	// el estado se calcula aqui
	public EstadoReserva getEstadoActual(LocalDateTime ahora) {
		if (estado == EstadoReserva.ACTIVA && ahora.isAfter(franja.finEn(fecha))) {
			return EstadoReserva.FINALIZADA;
		}
		return estado;
	}

	public boolean esFutura(LocalDateTime ahora) {
		return franja.inicioEn(fecha).isAfter(ahora);
	}

	// tiene que estar activa y faltar 24 horas o mas
	public boolean esCancelable(LocalDateTime ahora) {
		LocalDateTime limite = franja.inicioEn(fecha).minusHours(24);
		return estado == EstadoReserva.ACTIVA && !ahora.isAfter(limite);
	}

	public void cancelar() {
		estado = EstadoReserva.CANCELADA;
	}

	public void agregarLinea(Material material, int cantidad) {
		lineas.add(new LineaAlquiler(material, cantidad));
	}

	public void quitarLinea(Material material) {
		lineas.removeIf(linea -> linea.getMaterial().getId() == material.getId());
	}

	public double calcularPrecioTotal() {
		double total = pista.getPrecioFranja();
		for (LineaAlquiler linea : lineas) {
			total += linea.getSubtotal();
		}
		return total;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	// el codigo se pone al guardar la reserva
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Pista getPista() {
		return pista;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public Franja getFranja() {
		return franja;
	}

	public EstadoReserva getEstado() {
		return estado;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public List<LineaAlquiler> getLineas() {
		return lineas;
	}
}
