package service;

public class SesionCaducadaException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	public SesionCaducadaException() {
	super("Sesion caducada");
}
}
