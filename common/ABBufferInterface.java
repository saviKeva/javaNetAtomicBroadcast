package atomicBroadcast.common;

public interface ABBufferInterface {
	
	public int get(int id);
	public void put(int item);
	public String getBufferState();

}
