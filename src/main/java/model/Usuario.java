package model;


public abstract class Usuario {
	private int id;
	private String identificador;
	private String nombre;
	private String apellidos;
	private String correo;
	private String telefono;
	private String hashContrasena;
	private EstadoCuenta estado;

	
	protected Usuario(String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena) {
		this(0, identificador, nombre, apellidos, correo, telefono, hashContrasena, EstadoCuenta.ACTIVA);
	}

	/** Creamos 2 constructores para crear y otro con id para la base de datos que la lea el DAO */
	protected Usuario(int id, String identificador, String nombre, String apellidos, String correo, String telefono,
			String hashContrasena, EstadoCuenta estado) {
		this.id = id;
		this.identificador = identificador;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.correo = correo;
		this.telefono = telefono;
		this.hashContrasena = hashContrasena;
		this.estado = estado;
	}

	public abstract Rol getRol();

	public boolean estaActiva() {
		return estado == EstadoCuenta.ACTIVA;
	}

	public void darDeBaja() {
		estado = EstadoCuenta.BAJA;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getIdentificador() {
		return identificador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getHashContrasena() {
		return hashContrasena;
	}

	public void setHashContrasena(String hashContrasena) {
		this.hashContrasena = hashContrasena;
	}

	public EstadoCuenta getEstado() {
		return estado;
	}
}
