package atomicBroadcast.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import atomicBroadcast.common.ABBufferInterface;

public class RequestHandler extends Thread {

	private Socket clientSocket;
	private ABBufferInterface ab;

	public RequestHandler(Socket client, ABBufferInterface ab2) {
		this.clientSocket = client;
		this.ab = ab2;
	}

	@Override
	public void run() {
		try (Socket client = this.clientSocket;
				// first open output stream than input stream
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(client.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()))) {

			String in = br.readLine();
//		String[] data = in.split("#");
//		
//		String opCode = data[0];
//		if (data.length!=1) {
//			//array -> nema size kao array list
//			int num = Integer.parseInt(data[1]);
//			
//			
//		}

			if (in.equalsIgnoreCase("PUT")) {
				int elem = Integer.parseInt(br.readLine());

				ab.put(elem);
				pw.println("ACK");
			} else if (in.equalsIgnoreCase("GET")) {
				int id = Integer.parseInt(br.readLine());
				int elemReturn = ab.get(id);
				pw.println(elemReturn);
			}else {
				throw new IllegalArgumentException("Neocekivan kod operacije: " + in);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
