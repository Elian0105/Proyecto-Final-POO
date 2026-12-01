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

	public static void main(String[] args)
	{
		Servidor servidor = new Servidor();
		servidor.start();
	}
	@Override
	public void run()
	{	
		try
		{
			ServerSocket servidor = new ServerSocket(7000);
			
			System.out.println("Servidor iniciado correctamente.");
			
			while(true)
			{	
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
				
				System.out.println("Respaldo guardado: " + archivo);
			}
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
