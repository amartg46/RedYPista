package service;

public class AccesoDenegadoException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public AccesoDenegadoException() {
		super("Acceso denegado");
	}
}
