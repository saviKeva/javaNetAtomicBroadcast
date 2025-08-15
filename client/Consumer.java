package atomicBroadcast.client;

public class Consumer extends Thread {

	private int id;
	
	private ClientService cs;

	public Consumer(int id, ClientService cs) {
		this.id = id;
		this.cs = cs;
	}
	
	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			int item = cs.get(id);
			System.out.println("Consumer " +id+ " took " + item);
			try {
				sleep((int)(Math.random()*1000));
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			//System.out.println("Consumer " + id +" consumed "+ item);
			
		}
	}
}
