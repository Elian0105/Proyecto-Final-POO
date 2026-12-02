package visual;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JSeparator;
import javax.swing.border.LineBorder;

public class PanelReportes extends JPanel {
	private JSeparator separator;
	private JPanel panelGraficos;

	public PanelReportes() {
		setBackground(Color.WHITE);
		setLayout(null);

		JLabel lblTitulo = new JLabel("Reportes");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
		lblTitulo.setBounds(30, 20, 400, 45);
		add(lblTitulo);

		JLabel lblSubtitulo = new JLabel("Facturaci\u00F3n por per\u00EDodo, facturaci\u00F3n por sucursal y contratos por plan.");
		lblSubtitulo.setForeground(Color.GRAY);
		lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
		lblSubtitulo.setBounds(30, 70, 700, 25);
		add(lblSubtitulo);

		separator = new JSeparator();
		separator.setForeground(Color.BLACK);
		separator.setBackground(Color.BLACK);
		separator.setBounds(30, 110, 940, 2);
		add(separator);

		panelGraficos = new JPanel();
		panelGraficos.setBackground(Color.WHITE);
		panelGraficos.setBorder(new LineBorder(new Color(204, 204, 204)));
		panelGraficos.setBounds(30, 135, 940, 495);
		panelGraficos.setLayout(null);
		add(panelGraficos);
	}

	@Override
	public void setBounds(int x, int y, int width, int height) {
		super.setBounds(x, y, width, height);
		separator.setBounds(30, 110, width - 60, 2);
		panelGraficos.setBounds(30, 135, width - 60, height - 155);
	}
}