package service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
public class ServicioAuditoria {
	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	private static ServicioAuditoria instancia;
	private final Path ficheroLog = Path.of("auditoria.log");

	private ServicioAuditoria() {
	}
	public static ServicioAuditoria getInstancia() {
		if(instancia==null) {
			instancia=new ServicioAuditoria();
		}
		return instancia;
	}
	public void registrar(String evento, String idUsuario, String resultado) {
		String momento=LocalDateTime.now().format(FORMATO);
		String linea =momento + " | " + evento + " | "+ idUsuario + " | " + resultado + "\n";
		try {
			Files.writeString(ficheroLog, linea,
					StandardOpenOption.CREATE, StandardOpenOption.APPEND);
			
		}catch(IOException e) {
			System.err.println("No se ha podido escribir en el log: " + e.getMessage());
		}
	}
}
