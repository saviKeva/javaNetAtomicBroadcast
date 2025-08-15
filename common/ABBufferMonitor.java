package atomicBroadcast.common;

import java.util.concurrent.Semaphore;

public class ABBufferMonitor implements ABBufferInterface {

	private int B;
	private int N;
	
	private int[] buffer;
	private int cnt[];
	private int writeIndex;
	private int readIndex[];
	
	private Semaphore empty;
	private Semaphore mutex[];
	private Semaphore full[];
	private Semaphore mutexP;
	
	
	
	public ABBufferMonitor(int b, int n) {
		super();
		B = b;//kapacitet bafera
		N = n;
		
		this.buffer = new int[B];
		
		this.writeIndex =0;
		this.empty = new Semaphore(B);//za svaku poziciju bafera
		this.cnt = new int[B];//za svaku poziciju bafera koliko je puta procitano
		this.readIndex = new int[N];//svako ima svoj read index
		this.full = new Semaphore[N]; //za budjenje svih consumera
		this.mutex = new Semaphore[B];
		this.mutexP = new Semaphore(1);
		
		for (int i = 0; i < N; i++) {
			this.full[i] = new Semaphore(0);
		}

		for (int i = 0; i < B; i++) {
			this.mutex[i] = new Semaphore(1);
		}
		
	}

	@Override
	public int get(int id) {
		if(id<0 || id>=N) {
			return Integer.MIN_VALUE;
		}
		
		full[id].acquireUninterruptibly();
		int item = buffer[readIndex[id]];
		mutex[readIndex[id]].acquireUninterruptibly();
		
		cnt[readIndex[id]]++;
		if(cnt[readIndex[id]] == N) {
			cnt[readIndex[id]] = 0;
			empty.release();
		}
		
		mutex[readIndex[id]].release();
		readIndex[id] = (readIndex[id] +1)%B;
		
		return item;
	
	}

	@Override
	public void put(int item) {
		empty.acquireUninterruptibly();
		mutexP.acquireUninterruptibly();
		buffer[writeIndex] = item;
		writeIndex =(writeIndex +1)%B;
		mutexP.release();
		
		for(int i=0;i<full.length;i++) {
			full[i].release();
		}
		
		
	}

	@Override
	public String getBufferState() {
		
		StringBuilder sb  =  new StringBuilder();
		for(int i=0;i<B;i++) {
			sb.append(buffer[i]);
			if(i!=B-1) {
				sb.append(" ,");
			}
		}
		return sb.toString();
	}

}
