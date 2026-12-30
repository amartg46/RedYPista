package view;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Material;
import model.observer.Observer;


// TODO falta la tabla de material y que herede de VistaBase
public class PanelGestionMaterial extends JPanel implements Observer {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(String evento, Object datos) {
		if (evento.equals("STOCK_BAJO")) {
			mostrarAvisoStockBajo((Material) datos);
		}
	}

	public void mostrarAvisoStockBajo(Material material) {
		JOptionPane.showMessageDialog(this,
				"Quedan " + material.getStock() + " unidades de " + material.getNombre(),
				"Stock bajo", JOptionPane.WARNING_MESSAGE);
	}
}
