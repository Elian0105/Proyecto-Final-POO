package cliente;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

public class ClienteRespaldo {
	
	public static boolean enviarRespaldo()
	{
		try
		{
			DataInputStream entrada = new DataInputStream(new FileInputStream("altice.dat"));
			
			Socket enchufe = new Socket("127.0.0.1", 7000);
			
			DataOutputStream salida = new DataOutputStream(enchufe.getOutputStream());
			
			int dato;
			
			while((dato = entrada.read()) != -1)
			{
				salida.write(dato);
			}
			
			salida.flush();
			
			entrada.close();
			salida.close();
			enchufe.close();
			
			return true;
		}
		catch(IOException e)
		{
			e.printStackTrace();
			
			return false;
		}
	}
}
