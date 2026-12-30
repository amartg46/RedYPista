package model;

public class FactoriaUsuarios {

	public static Usuario crearUsuario(Rol r, String ident, String nombre, String apellidos, String correo, String telefono, String hashContrasena) {
		switch(r) {
		case CLIENTE:
			return new Cliente( ident, nombre, apellidos, correo, telefono, hashContrasena);
		case ADMINISTRADOR: 
			return new Administrador(ident,nombre,apellidos,correo,telefono,hashContrasena);
		default:
			throw new IllegalArgumentException("Rol desconocido "+ r);
		}
		
	}
	public static Usuario crearUsuario(int id, Rol r, String ident, String nombre, String apellidos, String correo, String telefono, String hashContrasena, EstadoCuenta estado) {
		switch(r) {
		case CLIENTE:
			return new Cliente(id, ident, nombre, apellidos,correo,telefono,hashContrasena, estado);
		case ADMINISTRADOR:
			return new Administrador(id, ident, nombre, apellidos, correo, telefono, hashContrasena, estado);
		default:
			throw new IllegalArgumentException("Rol desconocido: "+ r);
		}
	}
	
}
