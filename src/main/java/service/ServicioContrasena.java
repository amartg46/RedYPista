package service;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;//Genera números al azar imposibles de predecir
import java.util.Base64;//Convierte bytes en texto y al revés

import javax.crypto.SecretKeyFactory;//Hace la cuenta
import javax.crypto.spec.PBEKeySpec;//Es una caja con los datos de la cuenta

public class ServicioContrasena {
	private static final int ITERACIONES = 210_000;
	private static final int BYTES_SAL = 16;
	private static final int BITS_HASH = 512;

	//hash convierte la contrasela en un codigo del q no se puede volver atras. en la BBDD se guarda el codigo y al iniciar sesion se repite la cuenta con lo q escribe el usuario y se comparan los codigos
	//sal: bytes al azar que se mezclan con la contraseña, gracias a ella dos personas con la misma contraseña tendran codigos hashs distintos, se guarda junto al hash
	//PBKDF2 es el nombredde esa cuenta solo hay q llamarla
	
	public ServicioContrasena() {

	}

	public boolean cumplePolitica(String contrasena) {
		if(contrasena==null || contrasena.length()<8) {
			return false;
		}
		boolean isNumber=false;
		boolean isLetter=false;
		for(char c:contrasena.toCharArray()) {
			if(Character.isLetter(c)) {
				isLetter=true;
			}else if(Character.isDigit(c)) {
				isNumber=true;
			}
		}
		return isNumber&&isLetter;
	}

	public String calcularHash(String contrasena) {
		byte[] sal= new byte[BYTES_SAL];
		new SecureRandom().nextBytes(sal);//rellena el array al azar
		byte[] hash=derivar(contrasena, sal);
		String salTexto=Base64.getEncoder().encodeToString(sal);//pasa de byte a texto
		String hashTexto=Base64.getEncoder().encodeToString(hash);
		return salTexto + ": " + hashTexto;
	}

	public boolean verificar(String contrasena, String hash) {
		String []partes=hash.split(":");//separa el sal y el hashparte[0] sal y parte [1] el hash
		byte[]sal=Base64.getDecoder().decode(partes[0]);//recupera la sal, con getDecoder traduces de texto a bytes  y decode traduce
		String calculado=Base64.getEncoder().encodeToString(derivar(contrasena, sal));//derivar calcula el hash
		return calculado.equals(partes[1]);
	}
	//metodo privado para llamar a PBKDF2 en java
	//byte[] array de bytes, los hashses se calculan en bytes no en textos
	private byte[] derivar(String contrasena, byte[] sal) {
	    try {
	        PBEKeySpec datos = new PBEKeySpec(contrasena.toCharArray(), sal, ITERACIONES, BITS_HASH);
	        SecretKeyFactory fabrica = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512");//pide la cuenta por su nombre, si java no la conoce lanza excep
	        return fabrica.generateSecret(datos).getEncoded();
	    } catch (GeneralSecurityException e) {
	        throw new IllegalStateException("No se puede calcular el hash", e);
	    }
	}
}
