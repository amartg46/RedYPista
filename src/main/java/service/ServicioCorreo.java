package service;

import model.Reserva;
import model.Usuario;
import model.observer.Observer;

public class ServicioCorreo implements Observer {

	@Override
	public void actualizar(String evento, Object datos) {
		if (evento.equals("RESERVA_CANCELADA")) {
			Reserva reserva = (Reserva) datos;
			enviarAvisoCancelacion(reserva.getCliente(), reserva);
		}
	}

	// TODO enviar el correo de verdad, de momento solo sale por consola
	public boolean enviarAvisoCancelacion(Usuario usuario, Reserva reserva) {
		System.out.println("Para: " + usuario.getCorreo());
		System.out.println("Hola " + usuario.getNombre() + ", tu reserva de " + reserva.getPista().getNombre()
				+ " del " + reserva.getFecha() + " (" + reserva.getFranja() + ") se ha cancelado.");
		return false;
	}
}
