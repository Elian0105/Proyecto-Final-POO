package visual;

import javax.swing.JPanel;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Paint;

import javax.swing.JLabel;
import javax.swing.JSeparator;
import javax.swing.border.LineBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.DefaultDrawingSupplier;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import logico.Altice;
import logico.Factura;
import logico.Plan;
import logico.Reporte;

public class PanelReportes extends JPanel {
	private JSeparator separator;
	private JPanel panelGraficos;
	private ChartPanel graficoContrato;
	private ChartPanel graficoSucursal;
	private ChartPanel graficoPeriodo;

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
		
		crearGraficoContratosPorPlan();
		graficoFacturacionPorSucursal();
		graficoFacturacionPorPeriodo();
	}

	@Override
	public void setBounds(int x, int y, int width, int height) {
		super.setBounds(x, y, width, height);
		separator.setBounds(30, 110, width - 60, 2);
		panelGraficos.setBounds(30, 135, width - 60, height - 155);
		
		ajustarGraficos();
	}
	
	public void actualizarGraficos()
	{
		panelGraficos.removeAll();
		
		crearGraficoContratosPorPlan();
		graficoFacturacionPorSucursal();
		graficoFacturacionPorPeriodo();
		
		ajustarGraficos();
		
		panelGraficos.revalidate();
		panelGraficos.repaint();
	}
	
	private void ajustarGraficos()
	{
		int ancho = panelGraficos.getWidth();
		int alto = panelGraficos.getHeight();
		
		int anchoGrafico = (ancho - 60) / 2;
		int altoGrafico = alto * 38/ 100;
		
		graficoContrato.setBounds(20, 20, anchoGrafico, altoGrafico);
		graficoSucursal.setBounds(anchoGrafico + 40, 20, anchoGrafico, altoGrafico);
		graficoPeriodo.setBounds(20, altoGrafico + 65, ancho - 40, alto - altoGrafico - 85);
	}
	
	private void crearGraficoContratosPorPlan()
	{
		DefaultPieDataset datos = new DefaultPieDataset();
		
		for(Plan aux : Altice.getInstance().getMisPlanes())
		{
			int cantidad = Reporte.contarPlanEnContratos(aux);
			
			if(cantidad > 0)
			{
				datos.setValue(aux.getNombre(), cantidad);
			}
		}
		
		JFreeChart grafico = ChartFactory.createPieChart("Contratos activos por plan", datos, true, true, false);
		
		grafico.setBackgroundPaint(Color.WHITE);
		grafico.getTitle().setFont(new Font("Arial", Font.BOLD, 15));
		
		PiePlot plot = (PiePlot) grafico.getPlot();
		
		plot.setBackgroundPaint(Color.WHITE);
		plot.setOutlineVisible(false);
		
		plot.setLabelFont(new Font("Arial", Font.PLAIN, 12));
		plot.setLabelBackgroundPaint(Color.WHITE);
		
		grafico.getLegend().setItemFont(new Font("Arial", Font.PLAIN, 12));
		
		plot.setDrawingSupplier(new DefaultDrawingSupplier(
				new Paint[]
						{
							Color.BLUE.darker(),
							Color.GREEN.darker(),
							Color.ORANGE.darker(),
							Color.GRAY,
							Color.CYAN.darker(),
							Color.red.darker()
							
						},
						DefaultDrawingSupplier.DEFAULT_OUTLINE_PAINT_SEQUENCE,
						DefaultDrawingSupplier.DEFAULT_STROKE_SEQUENCE,
						DefaultDrawingSupplier.DEFAULT_OUTLINE_STROKE_SEQUENCE,
						DefaultDrawingSupplier.DEFAULT_SHAPE_SEQUENCE));
				
		
		graficoContrato = new ChartPanel(grafico);
		graficoContrato.setBounds(10, 10, 450, 230);
		
		panelGraficos.add(graficoContrato);
	}
	
	private void graficoFacturacionPorSucursal()
	{
		DefaultCategoryDataset datos = new DefaultCategoryDataset();
		
		String[] sucursales = {"Santiago Centro", "La Vega", "Moca", "Puerto Plata", "Santo Domingo"};
		
		for(String aux : sucursales)
		{
			float cantidad = Reporte.facturacionSucursal(aux);
			
			datos.setValue(cantidad, "Facturación", aux);
		}
		
		JFreeChart grafico = ChartFactory.createBarChart("Facturación por sucursal", "Sucursal", "Facturacion (RD$)", datos, PlotOrientation.VERTICAL, false, true, false);
		
		graficoSucursal = new ChartPanel(grafico);
		graficoSucursal.setBounds(480, 10, 450, 230);
		
		CategoryPlot plot = grafico.getCategoryPlot();
		
		plot.setBackgroundPaint(Color.WHITE);
		plot.setRangeGridlinePaint(Color.LIGHT_GRAY);
		plot.setOutlineVisible(false);
		
		plot.getDomainAxis().setLabelFont(new Font("Arial", Font.PLAIN, 12));
		plot.getRangeAxis().setLabelFont(new Font("Arial", Font.PLAIN, 12));
		
		plot.getDomainAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 12));
		plot.getRangeAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 12));
		
		BarRenderer renderer = (BarRenderer) plot.getRenderer();
		
		renderer.setBarPainter(new StandardBarPainter());
		renderer.setShadowVisible(false);
		renderer.setSeriesPaint(0, Color.BLACK);
		
		grafico.getTitle().setFont(new Font("Arial", Font.BOLD, 15));
		
		plot.getRenderer().setSeriesPaint(0, Color.BLACK);
		
		panelGraficos.add(graficoSucursal);
	}
	
	private void graficoFacturacionPorPeriodo()
	{
		DefaultCategoryDataset datos = new DefaultCategoryDataset();
		
		for(Factura aux : Altice.getInstance().getMisFacturas())
		{
			String periodo = aux.getPeriodo();
			
			float cantidad = Reporte.facturacionPeriodo(periodo);
			
			datos.setValue(cantidad, "Facturación", periodo);
		}
		
		JFreeChart grafico = ChartFactory.createLineChart("Facturación por periodo", "Periodo", "Facturacion (RD$)", datos, PlotOrientation.VERTICAL, false, true, false);
		
		CategoryPlot plot = grafico.getCategoryPlot();
		
		plot.setBackgroundPaint(Color.WHITE);
		plot.setRangeGridlinePaint(Color.LIGHT_GRAY);
		plot.setOutlineVisible(false);
		
		plot.getRenderer().setSeriesPaint(0, Color.BLACK);
		plot.getRenderer().setSeriesStroke(0, new BasicStroke(2.0f));
		
		plot.getDomainAxis().setLabelFont(new Font("Arial", Font.PLAIN, 12));
		plot.getRangeAxis().setLabelFont(new Font("Arial", Font.PLAIN, 12));
		
		plot.getDomainAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 12));
		plot.getRangeAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 12));
		
		
		grafico.getTitle().setFont(new Font("Arial", Font.BOLD, 15));
		
		LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
		
		renderer.setSeriesShapesVisible(0, true);
		
		graficoPeriodo = new ChartPanel(grafico);
		
		graficoPeriodo.setMaximumDrawWidth(Integer.MAX_VALUE);
		graficoPeriodo.setMaximumDrawHeight(Integer.MAX_VALUE);
		
		graficoPeriodo.setBounds(10, 250, 920, 235);
		
		panelGraficos.add(graficoPeriodo);
	}
}