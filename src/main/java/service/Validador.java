package service;

public class Validador {

	// son static porque no guardan datos
	public static boolean camposObligatorios(String... valores) {
		for (String valor : valores) {
			if (valor == null || valor.isBlank()) {
				return false;
			}
		}
		return true;
	}

	// nisi@unileon.es por ejemplo la cosa es algo@algo.algo
	public static boolean esCorreoValido(String correo) {
		return correo != null && correo.matches("[^@\\s]+@[^@\\s.]+(\\.[^@\\s.]+)+");
	}

	
	public static boolean esTelefonoValido(String telefono) {
		return telefono == null || telefono.isEmpty() || telefono.matches("[0-9]+");
	}

	
	public static boolean esPrecioValido(double precio) {
		double centimos = precio * 100;
		return precio > 0 && Math.abs(centimos - Math.round(centimos)) < 0.0001;
	}

	public static boolean noNegativo(int numero) {
		return numero >= 0;
	}
}
