package service;

import java.time.LocalDateTime;

import model.Rol;
import model.Sesion;
import model.Usuario;

public class GestorSesion {
private static GestorSesion instance;
private Sesion sesionActual;
private GestorSesion() {
	
}
public static GestorSesion getInstance() {
	if(instance==null) {
		instance=new GestorSesion();
	}
	return instance;
}
public void iniciar(Usuario usuario) {
	sesionActual=new Sesion(usuario);
}
public void cerrar() {
	sesionActual=null;
}
public Usuario comprobarAcceso(Rol r) {
	if(sesionActual==null) {
		throw new SesionCaducadaException();	
	}
	if(sesionActual.caducada(LocalDateTime.now())) {
		throw new SesionCaducadaException(); 
	}
	Usuario usuario=sesionActual.getUsuario();
	if(usuario.getRol()!=r) {
		 ServicioAuditoria.getInstancia().registrar("ACCESO_DENEGADO", usuario.getIdentificador(),
                 "necesita rol " + r);
         throw new AccesoDenegadoException();
	}
	sesionActual.renovar();
	return usuario;
	
}
public Usuario getUsuarioActual(Rol r) {
	if(sesionActual==null) {
		return null;
	}
	return sesionActual.getUsuario();
}

}
