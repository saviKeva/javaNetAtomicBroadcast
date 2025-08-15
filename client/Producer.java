package atomicBroadcast.client;

import atomicBroadcast.common.ABBufferInterface;

public class Producer extends Thread {
	int elem;
	int id;

	private ClientService service;

	public Producer(ClientService service, int id) {

		this.service = service;
		this.id =id;
	}

	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			int elem = (int) (Math.random() * 100 + 1);// produce
			service.put(elem);
			System.out.println("Producer " + id+" ubacio element " + elem);
			try {
				sleep((int) Math.random() * 1000);
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
		

	}

}
