package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import logico.Factura;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;

public class DetalleFactura extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblCliente;
	private JLabel lblCedula;
	private JLabel lblEstado;
	private JLabel lblCodigo;
	private JLabel lblContrato;
	private JLabel lblPlan;
	private JLabel lblFecha;
	private JLabel lblPeriodo;
	private JLabel lblSucursal;
	private JLabel lblSubtotal;
	private JLabel lblItbis;
	private JLabel lblTotal;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DetalleFactura dialog = new DetalleFactura();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	
	public DetalleFactura(Factura factura)
	{
		this();
		cargarDatos(factura);
	}
	
	public DetalleFactura() {
		
		setTitle("Altice - Factura");
		setResizable(false);
		setBounds(100, 100, 620, 620);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.WHITE);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		
		JLabel lblDetalle = new JLabel("Detalle de factura");
		lblDetalle.setBackground(Color.WHITE);
		lblDetalle.setForeground(Color.BLACK);
		lblDetalle.setFont(new Font("Arial", Font.BOLD, 28));
		lblDetalle.setBounds(30, 20, 540, 40);
		contentPanel.add(lblDetalle);
		{
			lblCodigo = new JLabel("FAC-0001");
			lblCodigo.setHorizontalAlignment(SwingConstants.LEFT);
			lblCodigo.setBackground(Color.WHITE);
			lblCodigo.setForeground(Color.BLACK);
			lblCodigo.setFont(new Font("Arial", Font.BOLD, 23));
			lblCodigo.setBounds(30, 83, 300, 35);
			contentPanel.add(lblCodigo);
		}
		{
			lblEstado = new JLabel("PENDIENTE");
			lblEstado.setHorizontalAlignment(SwingConstants.CENTER);
			lblEstado.setBackground(Color.BLACK);
			lblEstado.setForeground(Color.WHITE);
			lblEstado.setFont(new Font("Arial", Font.BOLD, 15));
			lblEstado.setBounds(430, 83, 140, 35);
			lblEstado.setOpaque(true);
			contentPanel.add(lblEstado);
		}
		
		JSeparator separator = new JSeparator();
		separator.setBackground(Color.BLACK);
		separator.setForeground(Color.BLACK);
		separator.setBounds(30, 70, 540, 2);
		contentPanel.add(separator);
		
		lblCliente = new JLabel("Cliente");
		lblCliente.setForeground(Color.BLACK);
		lblCliente.setFont(new Font("Arial", Font.BOLD, 16));
		lblCliente.setBounds(30, 161, 250, 25);
		contentPanel.add(lblCliente);
		
		lblCedula = new JLabel("C\u00E9dula");
		lblCedula.setForeground(Color.BLACK);
		lblCedula.setFont(new Font("Arial", Font.BOLD, 16));
		lblCedula.setBounds(310, 161, 250, 25);
		contentPanel.add(lblCedula);
		
		lblContrato = new JLabel("Contrato");
		lblContrato.setForeground(Color.BLACK);
		lblContrato.setFont(new Font("Arial", Font.BOLD, 16));
		lblContrato.setBounds(30, 221, 250, 25);
		contentPanel.add(lblContrato);
		
		lblPlan = new JLabel("Plan");
		lblPlan.setForeground(Color.BLACK);
		lblPlan.setFont(new Font("Arial", Font.BOLD, 16));
		lblPlan.setBounds(310, 221, 250, 25);
		contentPanel.add(lblPlan);
		
		lblFecha = new JLabel("Fecha");
		lblFecha.setFont(new Font("Arial", Font.BOLD, 16));
		lblFecha.setForeground(Color.BLACK);
		lblFecha.setBounds(30, 281, 250, 25);
		contentPanel.add(lblFecha);
		
		lblPeriodo = new JLabel("Periodo");
		lblPeriodo.setForeground(Color.BLACK);
		lblPeriodo.setFont(new Font("Arial", Font.BOLD, 16));
		lblPeriodo.setBounds(310, 281, 250, 25);
		contentPanel.add(lblPeriodo);
		
		lblSucursal = new JLabel("Sucursal");
		lblSucursal.setFont(new Font("Arial", Font.BOLD, 16));
		lblSucursal.setForeground(Color.BLACK);
		lblSucursal.setBounds(30, 341, 250, 25);
		contentPanel.add(lblSucursal);
		
		JLabel lblNewLabel = new JLabel("Cliente");
		lblNewLabel.setForeground(Color.GRAY);
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel.setBounds(30, 138, 56, 20);
		contentPanel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("C\u00E9dula");
		lblNewLabel_1.setForeground(Color.GRAY);
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(310, 138, 56, 20);
		contentPanel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Contrato");
		lblNewLabel_2.setForeground(Color.GRAY);
		lblNewLabel_2.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(30, 198, 56, 20);
		contentPanel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Plan");
		lblNewLabel_3.setForeground(Color.GRAY);
		lblNewLabel_3.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_3.setBounds(310, 198, 56, 20);
		contentPanel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Fecha");
		lblNewLabel_4.setForeground(Color.GRAY);
		lblNewLabel_4.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_4.setBounds(30, 258, 56, 20);
		contentPanel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Per\u00EDodo");
		lblNewLabel_5.setForeground(Color.GRAY);
		lblNewLabel_5.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_5.setBounds(310, 258, 56, 20);
		contentPanel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Sucursal");
		lblNewLabel_6.setForeground(Color.GRAY);
		lblNewLabel_6.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_6.setBounds(30, 318, 56, 20);
		contentPanel.add(lblNewLabel_6);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(Color.LIGHT_GRAY);
		separator_1.setBounds(30, 380, 540, 2);
		contentPanel.add(separator_1);
		
		lblSubtotal = new JLabel("Subtotal");
		lblSubtotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 16));
		lblSubtotal.setBounds(310, 390, 260, 30);
		contentPanel.add(lblSubtotal);
		
		JLabel lblNewLabel_7 = new JLabel("Subtotal");
		lblNewLabel_7.setFont(new Font("Arial", Font.PLAIN, 16));
		lblNewLabel_7.setBounds(30, 390, 200, 30);
		contentPanel.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("ITBIS (18%)");
		lblNewLabel_8.setFont(new Font("Arial", Font.PLAIN, 16));
		lblNewLabel_8.setBounds(30, 420, 200, 30);
		contentPanel.add(lblNewLabel_8);
		
		lblItbis = new JLabel("New label");
		lblItbis.setHorizontalAlignment(SwingConstants.RIGHT);
		lblItbis.setFont(new Font("Arial", Font.PLAIN, 16));
		lblItbis.setBounds(310, 420, 260, 30);
		contentPanel.add(lblItbis);
		
		JLabel lblNewLabel_9 = new JLabel("Total");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_9.setFont(new Font("Arial", Font.BOLD, 23));
		lblNewLabel_9.setBounds(30, 465, 200, 35);
		contentPanel.add(lblNewLabel_9);
		
		lblTotal = new JLabel("New label");
		lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotal.setFont(new Font("Arial", Font.BOLD, 23));
		lblTotal.setBounds(310, 465, 260, 35);
		contentPanel.add(lblTotal);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setForeground(Color.BLACK);
		separator_2.setBounds(30, 454, 540, 2);
		contentPanel.add(separator_2);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(Color.WHITE);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnCerrar = new JButton("Cerrar");
				btnCerrar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				btnCerrar.setBackground(Color.BLACK);
				btnCerrar.setForeground(Color.WHITE);
				btnCerrar.setFont(new Font("Arial", Font.BOLD, 15));
				btnCerrar.setActionCommand("Cancel");
				btnCerrar.setFocusPainted(false);
				btnCerrar.setOpaque(true);
				btnCerrar.setBorder(new LineBorder(Color.BLACK, 2));
				btnCerrar.setPreferredSize(new Dimension(140, 35));
				buttonPane.add(btnCerrar);
			}
		}
	}
	
	private void cargarDatos(Factura factura)
	{
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		
		lblCodigo.setText(factura.getId());
		lblEstado.setText(factura.isPagado() ? "PAGADA" : "PENDIENTE");
		lblCliente.setText(factura.getContrato().getCliente().getNombre());
		lblCedula.setText(factura.getContrato().getCliente().getCedula());
		lblContrato.setText(factura.getContrato().getId());
		lblPlan.setText(factura.getContrato().getPlan().getNombre());
		lblFecha.setText(formato.format(factura.getFecha()));
		lblSucursal.setText(factura.getSucursal());
		lblSubtotal.setText(String.format("RD$ %,.2f", factura.getSubtotal()));
		lblItbis.setText(String.format("RD$ %,.2f", factura.getItbis()));
		lblTotal.setText(String.format("RD$ %,.2f", factura.getTotal()));
		lblPeriodo.setText(factura.getPeriodo());
	}
}
