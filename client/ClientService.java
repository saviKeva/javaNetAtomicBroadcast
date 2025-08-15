package atomicBroadcast.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import atomicBroadcast.common.ABBufferInterface;

public class ClientService implements ABBufferInterface {

	private String host;
	private int port;

	public ClientService(String host, int port) {
		this.host = host;
		this.port = port;
	}

	@Override
	public int get(int id) {
		int item = Integer.MIN_VALUE;
		try (Socket server = new Socket(host, port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {

			pw.println("GET");
			pw.println(id);
			item = Integer.parseInt(br.readLine());// cekam element

		} catch (Exception e) {

			e.printStackTrace();
		}

		return item;
	}

	@Override
	public void put(int item) {
		try (Socket server = new Socket(host, port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()), true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {
			pw.println("PUT");
			pw.println(item);

			br.readLine();
			// cekam ack
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getBufferState() {
		
		return null;
	}

}
