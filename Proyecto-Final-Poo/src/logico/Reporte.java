package logico;

public class Reporte {

	public static int contarPlanEnContratos(Plan plan)
	{	
		int contador = 0;
		
		for(Contrato aux : Altice.getInstance().getMisContratos())
		{
			if(aux.isEstado())
			{
				if(aux.getPlan().getId().equalsIgnoreCase(plan.getId()))
				{
					contador++;
				}
			}
		}
		
		return contador;
	}
	
	public static float facturacionSucursal(String sucursal)
	{
		float precio = 0;
		
		for(Factura aux : Altice.getInstance().getMisFacturas())
		{
			if(aux.isPagado())
			{
				if(aux.getSucursal().equalsIgnoreCase(sucursal))
				{
					precio += aux.getTotal();
				}
			}
		}
		
		return precio;
	}
	
	public static float facturacionPeriodo(String periodo)
	{
		float precio = 0;
		
		for(Factura aux : Altice.getInstance().getMisFacturas())
		{
			if(aux.isPagado())
			{
				if(aux.getPeriodo().equalsIgnoreCase(periodo))
				{
					precio += aux.getTotal();
				}
			}
		}
		
		return precio;
	}
}
