package model;


public class Cliente extends Usuario {

	public Cliente(String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena) {
		super(identificador, nombre, apellidos, correo, telefono, hashContrasena);
	}

	public Cliente(int id, String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena, EstadoCuenta estado) {
		super(id, identificador, nombre, apellidos, correo, telefono, hashContrasena, estado);
	}

	@Override
	public Rol getRol() {
		return Rol.CLIENTE;
	}
}
