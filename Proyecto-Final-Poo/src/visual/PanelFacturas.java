package visual;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import logico.Altice;
import logico.Factura;

import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class PanelFacturas extends JPanel {
	private JTable table;
	private JButton btnGenerarFacturas;
	private JButton btnPagarFactura;
	private JScrollPane scrollPane; 
	private JTextField txtBuscar;
	private JButton btnBuscar;
	private JLabel lblPeriodo;
	private JSeparator separator;
	private JComboBox cmbEstado;
	private JButton btnVerDetalle;
	public PanelFacturas() {
		setBackground(Color.WHITE);
		setLayout(null);

		JLabel lblNewLabel = new JLabel("Facturas");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 28));
		lblNewLabel.setBounds(30, 20, 350, 45);
		add(lblNewLabel);

		lblPeriodo = new JLabel("Per\u00EDodo actual:");
		lblPeriodo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPeriodo.setForeground(Color.GRAY);
		lblPeriodo.setFont(new Font("Arial", Font.PLAIN, 15));
		lblPeriodo.setBounds(670, 25, 300, 35);
		add(lblPeriodo);

		JLabel lblNewLabel_2 = new JLabel("Genera y administra las facturas.");
		lblNewLabel_2.setForeground(Color.GRAY);
		lblNewLabel_2.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(30, 70, 650, 25);
		add(lblNewLabel_2);

		separator = new JSeparator();
		separator.setForeground(Color.BLACK);
		separator.setBackground(Color.BLACK);
		separator.setBounds(30, 110, 940, 2);
		add(separator);

		btnGenerarFacturas = new JButton("Generar facturas");
		btnGenerarFacturas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnGenerarFacturas);
				generarFacturas();
			}
		});
		btnGenerarFacturas.setFont(new Font("Arial", Font.BOLD, 15));
		btnGenerarFacturas.setFocusPainted(false);
		btnGenerarFacturas.setOpaque(true);
		btnGenerarFacturas.setBorder(new LineBorder(Color.BLACK, 2));
		btnGenerarFacturas.setBounds(30, 195, 200, 45);
		add(btnGenerarFacturas);

		btnPagarFactura = new JButton("Pagar factura");
		btnPagarFactura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnPagarFactura);
				pagarFacturaSeleccionada();
			}
		});
		btnPagarFactura.setFont(new Font("Arial", Font.BOLD, 15));
		btnPagarFactura.setFocusPainted(false);
		btnPagarFactura.setOpaque(true);
		btnPagarFactura.setBorder(new LineBorder(Color.BLACK, 2));
		btnPagarFactura.setBounds(245, 195, 180, 45);
		add(btnPagarFactura);

		scrollPane = new JScrollPane();
		scrollPane.setSize(940, 370);
		scrollPane.setLocation(30, 260);
		scrollPane.getViewport().setBackground(Color.WHITE);
		scrollPane.setBorder(new LineBorder(new Color(204, 204, 204)));
		add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
						"C\u00F3digo", "Cliente", "Plan", "Total", "Estado"
				}
				) {
			boolean[] columnEditables = new boolean[] {
					false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(140);
		table.getColumnModel().getColumn(1).setPreferredWidth(220);
		table.getColumnModel().getColumn(2).setPreferredWidth(200);
		table.getColumnModel().getColumn(3).setPreferredWidth(190);
		table.getColumnModel().getColumn(4).setPreferredWidth(190);
		darEstiloTabla(table);
		scrollPane.setViewportView(table);
		
		txtBuscar = new JTextField();
		txtBuscar.setBackground(Color.WHITE);
		txtBuscar.setToolTipText("Buscar por c\u00F3digo de factura");
		txtBuscar.setFont(new Font("Arial", Font.PLAIN, 15));
		txtBuscar.setBounds(30, 135, 800, 45);
		txtBuscar.setBorder(new CompoundBorder(new LineBorder(new Color(204, 204, 204)), new EmptyBorder(0, 10, 0, 0)));
		add(txtBuscar);
		txtBuscar.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarFacturas();
			}
		});
		btnBuscar.setForeground(Color.BLACK);
		btnBuscar.setBackground(Color.WHITE);
		btnBuscar.setBorder(new LineBorder(Color.BLACK, 2));
		btnBuscar.setFocusPainted(false);
		btnBuscar.setOpaque(true);
		btnBuscar.setFont(new Font("Arial", Font.BOLD, 15));
		btnBuscar.setBounds(845, 135, 125, 45);
		add(btnBuscar);
		
		cmbEstado = new JComboBox();
		cmbEstado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarFacturas();
			}
		});
		cmbEstado.setModel(new DefaultComboBoxModel(new String[] {"Todas", "Pagadas", "Pendientes"}));
		cmbEstado.setBackground(Color.WHITE);
		cmbEstado.setFont(new Font("Arial", Font.PLAIN, 15));
		cmbEstado.setBounds(720, 195, 250, 45);
		cmbEstado.setFocusable(false);
		add(cmbEstado);
		
		btnVerDetalle = new JButton("Ver detalle");
		btnVerDetalle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnVerDetalle);
				verDetalleFactura();
			}
		});
		btnVerDetalle.setForeground(Color.BLACK);
		btnVerDetalle.setBackground(Color.WHITE);
		btnVerDetalle.setFont(new Font("Arial", Font.BOLD, 15));
		btnVerDetalle.setBounds(440, 195, 160, 45);
		btnVerDetalle.setBorder(new LineBorder(Color.BLACK, 2));
		btnVerDetalle.setFocusable(false);
		btnVerDetalle.setOpaque(true);
		add(btnVerDetalle);
		marcarBoton(btnGenerarFacturas);
		mostrarPeriodo();
		cargarFacturas();
	}


	@Override
	public void setBounds(int x, int y, int width, int height) {
		super.setBounds(x, y, width, height);
		
		if(scrollPane == null || btnBuscar == null)
		{
			return;
		}
		
		lblPeriodo.setBounds(width - 330, 25, 300, 35);
		separator.setBounds(30, 110, width - 60, 2);
		
		txtBuscar.setBounds(30, 135, width - 200, 45);
		btnBuscar.setBounds(width - 155, 135, 125, 45);
		cmbEstado.setBounds(width - 280, 195, 250, 45);
		btnGenerarFacturas.setBounds(30, 195, 200, 45);
		btnPagarFactura.setBounds(245, 195, 180, 45);
		scrollPane.setBounds(30, 260, width - 60, height - 280);
	}
	
	private void verDetalleFactura()
	{
		int fila = table.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar una factura.");
			return;
		}
		
		String id = (String) table.getValueAt(fila, 0);
		
		Factura factura = Altice.getInstance().buscarFactura(id);
		
		if(factura != null)
		{
			DetalleFactura ventana = new DetalleFactura(factura);
			ventana.setModal(true);
			ventana.setVisible(true);
		}
	}
	private void marcarBoton(JButton elegido) {
		btnGenerarFacturas.setBackground(Color.WHITE);
		btnGenerarFacturas.setForeground(Color.BLACK);
		btnPagarFactura.setBackground(Color.WHITE);
		btnPagarFactura.setForeground(Color.BLACK);
		btnVerDetalle.setBackground(Color.WHITE);
		btnVerDetalle.setForeground(Color.BLACK);
		elegido.setBackground(Color.BLACK);
		elegido.setForeground(Color.WHITE);
	}

	private void darEstiloTabla(JTable tabla) {
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setFont(new Font("Arial", Font.PLAIN, 15));
		tabla.setRowHeight(40);
		tabla.setShowVerticalLines(false);
		tabla.setIntercellSpacing(new Dimension(0, 1));
		tabla.setGridColor(new Color(220, 220, 220));
		tabla.setSelectionBackground(new Color(238, 238, 238));
		tabla.setSelectionForeground(Color.BLACK);
		tabla.setFillsViewportHeight(true);

		DefaultTableCellRenderer celdas = new DefaultTableCellRenderer() {
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
				setBorder(new EmptyBorder(0, 15, 0, 0));
				return this;
			}
		};
		tabla.setDefaultRenderer(Object.class, celdas);

		JTableHeader encabezado = tabla.getTableHeader();
		encabezado.setReorderingAllowed(false);
		encabezado.setPreferredSize(new Dimension(940, 45));
		DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				setBackground(Color.BLACK);
				setForeground(Color.WHITE);
				setFont(new Font("Arial", Font.BOLD, 15));
				setBorder(new EmptyBorder(0, 15, 0, 0));
				return this;
			}
		};
		encabezado.setDefaultRenderer(renderer);
	}
	
	private void mostrarPeriodo()
	{
		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM");
		String periodo = formato.format(new Date());
		
		lblPeriodo.setText("Período actual: " + periodo);
	}
	
	public void actualizar()
	{
		cargarFacturas();
	}
	
	private void cargarFacturas()
	{
		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		
		modelo.setRowCount(0);
		
		String buscar = txtBuscar.getText().trim().toLowerCase();
		
		int estado = cmbEstado.getSelectedIndex();
		
		for(Factura aux : Altice.getInstance().getMisFacturas())
		{
			if(estado == 1 && !aux.isPagado())
			{
				continue;
			}
			
			if(estado == 2 && aux.isPagado())
			{
				continue;
			}
			
			if(aux.getId().toLowerCase().contains(buscar))
			{
				Object[] fila = {aux.getId(), aux.getContrato().getCliente().getNombre(), aux.getContrato().getPlan().getNombre(), aux.getTotal(),
						aux.isPagado() ? "Pagada" : "Pendiente"};
		
				modelo.addRow(fila);
			}
		}
	}
	
	private void generarFacturas()
	{
		int opcion = JOptionPane.showConfirmDialog(null, "¿Desea generar las facturas del período actual?", "Generar facturas", JOptionPane.YES_NO_OPTION);
		
		if(opcion == JOptionPane.YES_OPTION)
		{
			String sucursal = Altice.getLoginUser().getSucursal();
			
			int cantidad = Altice.getInstance().generarFacturas(sucursal);
			
			if(cantidad > 0)
			{
				Login.guardarDatos();
				
				JOptionPane.showMessageDialog(null, "Facturas generadas correctamente: " + cantidad);
			}
			else
			{
				JOptionPane.showMessageDialog(null, "No hay nuevas facturas para generar.");
			}
			
			txtBuscar.setText("");
			mostrarPeriodo();
			cargarFacturas();
		}
	}
	
	private void pagarFacturaSeleccionada()
	{
		int fila = table.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar una factura.");
			return;
		}
		
		String id = table.getValueAt(fila, 0).toString();
		
		Factura factura = Altice.getInstance().buscarFactura(id);
		
		if(factura == null || factura.isPagado())
		{
			JOptionPane.showMessageDialog(null, "La factura no está disponible para pagar.");
			return;
		}
		
		int opcion = JOptionPane.showConfirmDialog(null, "¿Desea pagar la factura " + id + "?\nTotal: RD$" + factura.getTotal(), "Pagar factura", JOptionPane.YES_NO_OPTION);
		
		if(opcion == JOptionPane.YES_OPTION)
		{
			if(Altice.getInstance().pagarFactura(id))
			{
				Login.guardarDatos();
				
				JOptionPane.showMessageDialog(null, "Factura pagada correctamente.");
				
				cargarFacturas();
			}
			else
			{
				JOptionPane.showMessageDialog(null, "No se pudo pagar la factura.");
			}
		}
	}
}