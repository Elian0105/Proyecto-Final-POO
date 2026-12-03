package servidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Servidor extends Thread{

	private ServerSocket servidor;
	
	public Servidor() throws IOException
	{
		servidor = new ServerSocket(7000);
	}
	@Override
	public void run()
	{	
		try
		{
			System.out.println("Servidor iniciado correctamente.");
			
				System.out.println("Esperando cliente...");
				
				Socket info = servidor.accept();
				
				System.out.println("Cliente conectado.");
				
				String archivo = formatoArchivo();
				
				DataInputStream entrada = new DataInputStream(info.getInputStream());
				DataOutputStream salida = new DataOutputStream(new FileOutputStream(archivo));
				
				int dato;
				
				while((dato = entrada.read()) != -1)
				{
					salida.write(dato);
				}
				
				salida.flush();
				entrada.close();
				salida.close();
				info.close();
				servidor.close();
				
				System.out.println("Respaldo guardado: " + archivo);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	
	private String formatoArchivo()
	{
		String fecha = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
		String archivo = "AlticeRespaldo-";
		
		return archivo + fecha + ".dat";
	}
}
