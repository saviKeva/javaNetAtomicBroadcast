package atomicBroadcast.common;

import atomicBroadcast.client.ClientService;
import atomicBroadcast.client.Consumer;
import atomicBroadcast.client.Producer;

public class Test {
	static Consumer consumers[];
	static Producer producers[];
	
	
	public static void main(String[] args) {
		int numP = 1;
		int numC = 7;
		consumers = new Consumer[numC];
		producers = new Producer[numP];
		ClientService cs = new ClientService("localhost", 6000);
		for(int i=0;i<numP;i++) {
			producers[i] = new Producer(cs,i);
		}
		for(int i=0;i<numC;i++) {
			consumers[i] = new Consumer(i,cs);
		}
		
		for(int i=0;i<numP;i++) {
			producers[i].start();
		}
		for(int i=0;i<numC;i++) {
			consumers[i].start();
		}
		
	}

}
