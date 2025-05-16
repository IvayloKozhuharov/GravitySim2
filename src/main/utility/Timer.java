package main.utility;

/**
 * A timer class. It can be used in static mode, without initializing an object, by using the print static method.
 * It can also be used in instance mode where you can set a number of timers for different purposes by creating an object.
 */
public class Timer
{
	// Static part of timer. 
	public static long start = System.currentTimeMillis();
	
	/**
	 * Gives the time from the last time this function was called, or from the first time this class was invoked. 
	 * @param input A message to be output along with the time.
	 */
	public static void print(String input) {
		long temp = System.currentTimeMillis();
		System.out.println(input + " " + (temp - start) + " ms");
		start = temp;
	}
	
	// Instance part of timer.
	private long[] starts;
	
	/**
	 * A constructor that initializes an array of timers.
	 * @param size How many timer slots to initialize;
	 */
	public Timer(int size) {
		starts = new long[size];
	}
	
	/**
	 * Start a timer in one of the timer slots.
	 * @param index The timer slot to start.
	 * @return False if out of bounds, True otherwise.
	 */
	public boolean startTimer(int index) {
		if(index < 0 || index >= starts.length) {
			return false;
		}
		starts[index] = System.currentTimeMillis();
		return true;
	}
	
	/**
	 * Reset a timer.
	 * @param index The index of the timer to reset.
	 * @return The time in milliseconds that the timer has been going for.
	 */
	public long reset(int index) {
		if(index < 0 || index >= starts.length) {
			return 0;
		}
		long output = System.currentTimeMillis() - starts[index];
		starts[index] = System.currentTimeMillis();
		return output;
	}
}
