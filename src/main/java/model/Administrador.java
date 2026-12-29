package model;


public class Administrador extends Usuario {

	public Administrador(String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena) {
		super(identificador, nombre, apellidos, correo, telefono, hashContrasena);
	}

	/** Creamos 2 constructores para crear y otro con id para la base de datos que la lea el DAO */
	public Administrador(int id, String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena, EstadoCuenta estado) {
		super(id, identificador, nombre, apellidos, correo, telefono, hashContrasena, estado);
	}

	@Override
	public Rol getRol() {
		return Rol.ADMINISTRADOR;
	}
}
