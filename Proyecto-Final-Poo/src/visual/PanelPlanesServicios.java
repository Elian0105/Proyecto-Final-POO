package visual;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import logico.Altice;
import logico.Internet;
import logico.Plan;
import logico.Servicio;
import logico.Telefonia;
import logico.Television;

import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSeparator;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class PanelPlanesServicios extends JPanel {
	private JTable tablePlanes;
	private JTable tableServicios;
	private JButton btnPlanes;
	private JButton btnServicios;
	private JButton btnNuevoPlan;
	private JButton btnNuevoServicio;
	private JButton btnEliminar;
	private JScrollPane scrollPlanes;
	private JScrollPane scrollServicios;
	private JComboBox cmbEstado;
	private JLabel Titulo;
	private JLabel lblNewLabel;
	private JButton btnVerDetalle;
	private JButton btnActivar;

	public PanelPlanesServicios() {
		setBackground(Color.WHITE);
		setLayout(null);

		Titulo = new JLabel("Planes y servicios");
		Titulo.setFont(new Font("Arial", Font.BOLD, 28));
		Titulo.setBounds(30, 20, 400, 45);
		add(Titulo);

		lblNewLabel = new JLabel("Administra los planes y servicios disponibles de Altice.");
		lblNewLabel.setForeground(Color.GRAY);
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel.setBounds(30, 70, 650, 25);
		add(lblNewLabel);

		btnPlanes = new JButton("Planes");
		btnPlanes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPlanes(true);
			}
		});
		btnPlanes.setFont(new Font("Arial", Font.BOLD, 15));
		btnPlanes.setFocusPainted(false);
		btnPlanes.setBorderPainted(false);
		btnPlanes.setOpaque(true);
		btnPlanes.setBounds(30, 115, 130, 42);
		add(btnPlanes);

		btnServicios = new JButton("Servicios");
		btnServicios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPlanes(false);
			}
		});
		btnServicios.setFont(new Font("Arial", Font.BOLD, 15));
		btnServicios.setFocusPainted(false);
		btnServicios.setBorderPainted(false);
		btnServicios.setOpaque(true);
		btnServicios.setBounds(160, 115, 130, 42);
		add(btnServicios);

		JSeparator separator = new JSeparator();
		separator.setForeground(Color.BLACK);
		separator.setBackground(Color.BLACK);
		separator.setBounds(30, 157, 940, 2);
		add(separator);

		btnNuevoPlan = new JButton("Nuevo plan");
		btnNuevoPlan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnNuevoPlan);
				
				if (Altice.getInstance().getMisServicios().isEmpty()) 
				{
				    JOptionPane.showMessageDialog(null, "Debe registrar al menos un servicio antes de crear un plan.");
				    return;
				}
				
				boolean hayServicios = false;
				
				for (Servicio aux : Altice.getInstance().getMisServicios()) {

				    if (aux.isEstado()) 
				    {
				    	hayServicios = true;
				        break;
				    }
				}

				if (!hayServicios) 
				{
					JOptionPane.showMessageDialog(null, "Debe existir al menos un servicio activo para crear un plan.");
				    return;
				}
				
				
				RegPlan ventana = new RegPlan(); 
				
				ventana.setModal(true);
				ventana.setVisible(true);
				
				cargarPlanes();
			}
		});
		btnNuevoPlan.setFont(new Font("Arial", Font.BOLD, 15));
		btnNuevoPlan.setFocusPainted(false);
		btnNuevoPlan.setOpaque(true);
		btnNuevoPlan.setBorder(new LineBorder(Color.BLACK, 2));
		btnNuevoPlan.setBounds(30, 180, 170, 45);
		add(btnNuevoPlan);

		btnNuevoServicio = new JButton("Nuevo servicio");
		btnNuevoServicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnNuevoServicio);
				
				RegServicio ventana = new RegServicio();
				
				ventana.setModal(true);
				ventana.setVisible(true);
				
				cargarServicios();
			}
		});
		btnNuevoServicio.setFont(new Font("Arial", Font.BOLD, 15));
		btnNuevoServicio.setFocusPainted(false);
		btnNuevoServicio.setOpaque(true);
		btnNuevoServicio.setBorder(new LineBorder(Color.BLACK, 2));
		btnNuevoServicio.setBounds(215, 180, 200, 45);
		add(btnNuevoServicio);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnEliminar);
				eliminarSeleccionado();
			}
		});
		btnEliminar.setFont(new Font("Arial", Font.BOLD, 15));
		btnEliminar.setFocusPainted(false);
		btnEliminar.setOpaque(true);
		btnEliminar.setBorder(new LineBorder(Color.BLACK, 2));
		btnEliminar.setBounds(430, 180, 150, 45);
		add(btnEliminar);

		scrollPlanes = new JScrollPane();
		scrollPlanes.getViewport().setBackground(Color.WHITE);
		scrollPlanes.setBorder(new LineBorder(new Color(204, 204, 204)));
		add(scrollPlanes);

		tablePlanes = new JTable();
		tablePlanes.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"C\u00F3digo", "Nombre", "Servicios", "Descuento", "Precio mensual", "Estado"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tablePlanes.getColumnModel().getColumn(0).setPreferredWidth(120);
		tablePlanes.getColumnModel().getColumn(1).setPreferredWidth(190);
		tablePlanes.getColumnModel().getColumn(2).setPreferredWidth(270);
		tablePlanes.getColumnModel().getColumn(3).setPreferredWidth(130);
		tablePlanes.getColumnModel().getColumn(4).setPreferredWidth(170);
		tablePlanes.getColumnModel().getColumn(5).setPreferredWidth(110);
		darEstiloTabla(tablePlanes);
		scrollPlanes.setViewportView(tablePlanes);

		scrollServicios = new JScrollPane();
		scrollServicios.getViewport().setBackground(Color.WHITE);
		scrollServicios.setBorder(new LineBorder(new Color(204, 204, 204)));
		add(scrollServicios);

		tableServicios = new JTable();
		tableServicios.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"C\u00F3digo", "Tipo", "Nombre", "Descripci\u00F3n", "Precio", "Estado"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tableServicios.getColumnModel().getColumn(0).setPreferredWidth(110);
		tableServicios.getColumnModel().getColumn(1).setPreferredWidth(120);
		tableServicios.getColumnModel().getColumn(2).setPreferredWidth(200);
		tableServicios.getColumnModel().getColumn(3).setPreferredWidth(330);
		tableServicios.getColumnModel().getColumn(4).setPreferredWidth(130);
		tableServicios.getColumnModel().getColumn(5).setPreferredWidth(110);
		darEstiloTabla(tableServicios);
		scrollServicios.setViewportView(tableServicios);

		mostrarPlanes(true);
		
		cmbEstado = new JComboBox();
		cmbEstado.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				cargarPlanes();
				cargarServicios();
			}
		});
		cmbEstado.setModel(new DefaultComboBoxModel(new String[] {"Todos", "Activos", "Inactivos"}));
		cmbEstado.setBackground(Color.WHITE);
		cmbEstado.setFont(new Font("Arial", Font.PLAIN, 15));
		cmbEstado.setBounds(720, 110, 250, 40);
		cmbEstado.setFocusable(false);
		add(cmbEstado);
		
		btnVerDetalle = new JButton("Ver detalle");
		btnVerDetalle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnVerDetalle);
				verDetalle();
			}
		});
		btnVerDetalle.setFont(new Font("Arial", Font.BOLD, 15));
		btnVerDetalle.setForeground(Color.BLACK);
		btnVerDetalle.setBackground(Color.WHITE);
		btnVerDetalle.setFocusPainted(false);
		btnVerDetalle.setOpaque(true);
		btnVerDetalle.setBorder(new LineBorder(Color.black, 2));
		btnVerDetalle.setBounds(595, 180, 160, 45);
		add(btnVerDetalle);
		
		btnActivar = new JButton("Activar");
		btnActivar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marcarBoton(btnActivar);
				activarSeleccionado();
			}
		});
		btnActivar.setFont(new Font("Arial", Font.BOLD, 15));
		btnActivar.setForeground(Color.BLACK);
		btnActivar.setBackground(Color.WHITE);
		btnActivar.setFocusPainted(false);
		btnActivar.setOpaque(true);
		btnActivar.setBorder(new LineBorder(Color.BLACK, 2));
		btnActivar.setBounds(770, 180, 140, 45);
		add(btnActivar);
		marcarBoton(btnNuevoPlan);
		cargarPlanes();
		cargarServicios();
	}

	
	@Override
	public void setBounds(int x, int y, int width, int height) {
		super.setBounds(x, y, width, height);
		int margin = 30;
		int contentW = width - 2 * margin;
		int contentH = height - 245;
		for (Component c : getComponents()) {
			if (c instanceof JSeparator) c.setBounds(margin, 157, contentW, 2);
			if (c == scrollPlanes || c == scrollServicios) c.setBounds(margin, 245, contentW, contentH);
		}
		
		if(cmbEstado != null)
		{
			cmbEstado.setBounds(width - 280, 110, 250, 40);
		}
	}
	
	private void verDetalle()
	{
		if(scrollPlanes.isVisible())
		{
			verDetallePlan();
		}
		else
		{
			verDetalleServicio();
		}
	}

	private void verDetalleServicio() {
		
		int fila = tableServicios.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un servicio.");
			return;
		}
		
		String codigo = (String) tableServicios.getValueAt(fila, 0);
		
		Servicio servicio = Altice.getInstance().buscarServicio(codigo);
		
		if(servicio != null)
		{
			RegServicio ventana = new RegServicio(servicio);
			ventana.setModal(true);
			ventana.setVisible(true);
		}
		
	}


	private void verDetallePlan() {
		
		int fila = tablePlanes.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un plan.");
			return;
		}
		
		String codigo = (String) tablePlanes.getValueAt(fila, 0);
		
		Plan plan = Altice.getInstance().buscarPlan(codigo);
		
		if(plan != null)
		{
			RegPlan ventana = new RegPlan(plan);
			ventana.setModal(true);
			ventana.setVisible(true);
		}
		
	}


	private void mostrarPlanes(boolean planes) {
		
		tablePlanes.clearSelection();
		tableServicios.clearSelection();
		
		scrollPlanes.setVisible(planes);
		scrollServicios.setVisible(!planes);
		if(planes) {
			btnPlanes.setBackground(Color.BLACK);
			btnPlanes.setForeground(Color.WHITE);
			btnServicios.setBackground(Color.WHITE);
			btnServicios.setForeground(Color.BLACK);
		}
		else {
			btnServicios.setBackground(Color.BLACK);
			btnServicios.setForeground(Color.WHITE);
			btnPlanes.setBackground(Color.WHITE);
			btnPlanes.setForeground(Color.BLACK);
		}
	}
	
	private void eliminarSeleccionado()
	{
		if(scrollPlanes.isVisible())
		{
			eliminarPlanSeleccionado();
		}
		else
		{
			eliminarServicioSeleccionado();
		}
	}

	private void eliminarServicioSeleccionado() {
		
		int fila = tableServicios.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un servicio.");
			return;
		}
		
		String codigo = (String) tableServicios.getValueAt(fila, 0);
		
		int opcion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar el servicio " + codigo + "?", "Eliminar servicio", JOptionPane.YES_NO_OPTION);
		
		if(opcion == JOptionPane.YES_OPTION)
		{
			boolean confirmacion = Altice.getInstance().eliminarServicio(codigo);
			
			if(confirmacion)
			{
				JOptionPane.showMessageDialog(null, "Servicio eliminado correctamente.");
				cargarServicios();
			}
			else
			{
				JOptionPane.showMessageDialog(null, "No se pudo eliminar el servicio. Verifique si pertenece a un plan activo.");
			}
		}
		
	}


	private void eliminarPlanSeleccionado() {
		
		int fila = tablePlanes.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un plan.");
			return;
		}
		
		String codigo = (String) tablePlanes.getValueAt(fila, 0);
		
		int opcion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar el plan " + codigo + "?", "Eliminar plan", JOptionPane.YES_NO_OPTION);
		
		if(opcion == JOptionPane.YES_OPTION)
		{
			boolean confirmacion = Altice.getInstance().eliminarPlan(codigo);
			
			if(confirmacion)
			{
				JOptionPane.showMessageDialog(null, "Plan eliminado correctamente.");
				cargarPlanes();
			}
			else
			{
				JOptionPane.showMessageDialog(null, "No se pudo eliminar el plan.");
			}
		}
		
	}


	private void marcarBoton(JButton elegido) {
		btnNuevoPlan.setBackground(Color.WHITE);
		btnNuevoPlan.setForeground(Color.BLACK);
		btnNuevoServicio.setBackground(Color.WHITE);
		btnNuevoServicio.setForeground(Color.BLACK);
		btnEliminar.setBackground(Color.WHITE);
		btnEliminar.setForeground(Color.BLACK);
		btnVerDetalle.setBackground(Color.WHITE);
		btnVerDetalle.setForeground(Color.BLACK);
		btnActivar.setBackground(Color.WHITE);
		btnActivar.setForeground(Color.BLACK);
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
	
	public void actualizar()
	{
		cargarPlanes();
		cargarServicios();
	}
	
	private void cargarPlanes()
	{
		DefaultTableModel modelo = (DefaultTableModel) tablePlanes.getModel();
		
		modelo.setRowCount(0);
		
		int estado = cmbEstado.getSelectedIndex();
		
		for(Plan aux : Altice.getInstance().getMisPlanes())
		{
			if(estado == 1 && !aux.isEstado())
			{
				continue;
			}
			
			if(estado == 2 && aux.isEstado())
			{
				continue;
			}
			
			String servicios = "";
			
			for(Servicio servicio : aux.getServicios())
			{
				if(!servicios.isEmpty())
				{
					servicios += ", ";
				}
				
				servicios += servicio.getNombre();
			}
			
			Object[] fila = {aux.getId(), aux.getNombre(), servicios, aux.getDescuento() + "%", aux.calcularPrecio(), 
					aux.isEstado() ? "Activo" : "Inactivo"};
			
			
			modelo.addRow(fila);
		}
	}
	
	private void cargarServicios()
	{
		DefaultTableModel modelo = (DefaultTableModel) tableServicios.getModel();
		
		modelo.setRowCount(0);
		
		int estado = cmbEstado.getSelectedIndex();
		
		for(Servicio aux : Altice.getInstance().getMisServicios())
		{
			if(estado == 1 && !aux.isEstado())
			{
				continue;
			}
			
			if(estado == 2 && aux.isEstado())
			{
				continue;
			}
			
			String tipo = "";
			
			if(aux instanceof Internet)
			{
				tipo += "Internet";
			}
			else if(aux instanceof Telefonia)
			{
				tipo += "Telefon\u00EDa";
			}
			else if(aux instanceof Television)
			{
				tipo = "Televisi\u00F3n";
			}
			else
			{
				tipo = "No encontrado";
			}
			
			Object[] fila = {aux.getId(), tipo, aux.getNombre(), aux.getDescripcion(), aux.calcularPrecio(), 
					aux.isEstado() ? "Activo" : "Inactivo"};
			
			modelo.addRow(fila);
		}
	}
	
	private void activarSeleccionado()
	{
		if(scrollPlanes.isVisible())
		{
			activarPlanSeleccionado();
		}
		else
		{
			activarServicioSeleccionado();
		}
	}


	private void activarServicioSeleccionado() {
		
		int fila = tableServicios.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un servicio.");
			return;
		}
		
		String codigo = (String) tableServicios.getValueAt(fila, 0);
		
		if(Altice.getInstance().activarServicio(codigo))
		{
			JOptionPane.showMessageDialog(null, "Servicio activado correctamente.");
			cargarServicios();
		}
		else
		{
			JOptionPane.showMessageDialog(null, "No se pudo activar el servicio");
		}
		
	}


	private void activarPlanSeleccionado() {
		
		int fila = tablePlanes.getSelectedRow();
		
		if(fila == -1)
		{
			JOptionPane.showMessageDialog(null, "Debe seleccionar un plan.");
			return;
		}
		
		String codigo = (String) tablePlanes.getValueAt(fila, 0);
		
		if(Altice.getInstance().activarPlan(codigo))
		{
			JOptionPane.showMessageDialog(null, "Plan activado correctamente.");
			cargarPlanes();
		}
		else
		{
			JOptionPane.showMessageDialog(null, "No se pudo activar el plan. Verifique su estado y sus servicios.");
		}
		
	}
}