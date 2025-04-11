package ProcessScheduler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.concurrent.TimeUnit;

/**
 * CPU Thread. Runs a python script from a given PCB.
 *
 */
public class CPU extends Thread {

	/**
	 * Instance fields used in constructor for parsing in other objects
	 */
	private boolean running = true; // if CPU is actively executing a process
	private ProcessControlBlock PCB = null;
	private EventLog log = null;

	public CPU(ProcessControlBlock PCB, EventLog log) {
		this.PCB = PCB;
		this.log = log;
	}

	/**
	 * Run method - Runs a python process when called.
	 * use ProcessBuilder to run a Python process
	 * You should put the current CPU thread to sleep for the time the python script
	 * should run for.
	 * and wait until python script is completed (use waitFor())
	 * store the output of Python script in PCB
	 * record the total execution time
	 * set the state to be 'terminated'
	 * record the number of context switches
	 * Save the PCB output in the EventLog (e.g., P01: Complete, Context Switches:
	 * 0, Output: Sum is 9)
	 * 
	 */
	public void run(){
		// TODO
		ProcessBuilder pb = new ProcessBuilder("/usr/bin/python3", PCB.getProcessPath());
		
		pb.redirectErrorStream(true);
		try {
			Process p = pb.start();
			Thread.sleep(PCB.getCPUBurstTime());
			BufferedReader in = new BufferedReader(new InputStreamReader(p.getInputStream()));
			String line;
			while ((line = in.readLine()) != null) {
			    PCB.setPCBResult(line);
			}
			in.close();
			//p.waitFor();
			PCB.setExecutionTime(System.currentTimeMillis());
			PCB.setState("terminated");
			PCB.addContextSwitch();// context switches at the start is always 1 and gets incremented if more (not 0 to initialize with) so 1 represents what it  should be (0) in the console
			if(PCB.getQuanta()) {
		    	Thread.sleep(PCB.getQuantumTime());
				}
			else {
				Thread.sleep(PCB.getCPUBurstTime());
			}
			
		} catch (IOException e) {
			
		} catch (InterruptedException e) {
			
		} 
	}

	public ProcessControlBlock getPCB() {
		return this.PCB;
	}

	public boolean getRunning() {
		return this.running;
	}

}
