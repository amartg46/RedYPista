package model;

public class LineaAlquiler {
	private Material material;
	private int cantidad;
	private double precioUnitario;

	public LineaAlquiler(Material material, int cantidad) {
		this.material = material;
		this.cantidad = cantidad;
		this.precioUnitario = material.getPrecioAlquiler();
	}

	// 2 constructores para la base de datos
	public LineaAlquiler(Material material, int cantidad, double precioUnitario) {
		this.material = material;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}

	public double getSubtotal() {
		return cantidad * precioUnitario;
	}

	public Material getMaterial() {
		return material;
	}

	public int getCantidad() {
		return cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}
}
