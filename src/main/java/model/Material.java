package model;

import java.util.ArrayList;
import java.util.List;

import model.observer.Observer;


public class Material {
	private int id;
	private String nombre;
	private Deporte deporte;
	private double precioAlquiler;
	private int stock;
	private int umbralAviso;
	private EstadoMaterial estado;
	private List<Observer> observadores = new ArrayList<>();

	
	public Material(String nombre, Deporte deporte, double precioAlquiler, int stock, int umbralAviso) {
		this.nombre = nombre;
		this.deporte = deporte;
		this.precioAlquiler = precioAlquiler;
		this.stock = stock;
		this.umbralAviso = umbralAviso;
		this.estado = EstadoMaterial.ACTIVO;
	}

	/** Creamos 2 constructores para crear y otro con id para la base de datos que la lea el DAO */
	public Material(int id, String nombre, Deporte deporte, double precioAlquiler, int stock, int umbralAviso,
			EstadoMaterial estado) {
		this.id = id;
		this.nombre = nombre;
		this.deporte = deporte;
		this.precioAlquiler = precioAlquiler;
		this.stock = stock;
		this.umbralAviso = umbralAviso;
		this.estado = estado;
	}

	public boolean stockBajo() {
		return stock < umbralAviso;
	}

	
	public void darDeBaja() {
		estado = EstadoMaterial.BAJA;
	}

	public void suscribir(Observer observador) {
		observadores.add(observador);
	}

	// se llama despues de guardar los cambios del material
	public void notificar() {
		if (stockBajo()) {
			for (Observer o : observadores) {
				o.actualizar("STOCK_BAJO", this);
			}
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

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Deporte getDeporte() {
		return deporte;
	}

	public void setDeporte(Deporte deporte) {
		this.deporte = deporte;
	}

	public double getPrecioAlquiler() {
		return precioAlquiler;
	}

	public void setPrecioAlquiler(double precioAlquiler) {
		this.precioAlquiler = precioAlquiler;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getUmbralAviso() {
		return umbralAviso;
	}

	public void setUmbralAviso(int umbralAviso) {
		this.umbralAviso = umbralAviso;
	}

	public EstadoMaterial getEstado() {
		return estado;
	}
}
