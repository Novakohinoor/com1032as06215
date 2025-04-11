package ProcessScheduler;


import java.util.Queue;

/**
 *Thread to obtain a job from the job queue and add it to the ready queue.
 */
public class ProcessCreator implements Runnable {
	private JobQueue jobQueue = null;
	private Queue<ProcessControlBlock> readyQueue = null;
	private EventLog log = null;

	public ProcessCreator(JobQueue jobQueue, Queue<ProcessControlBlock> readyQueue, EventLog log) {
		this.jobQueue = jobQueue;
		this.readyQueue = readyQueue;
		this.log = log;
	}
	/**
	 * Synchronizes access to the jobQueue so no other thread can modify it while processing.
	 * Removes a PCB from the job queue.
	 * Sets state to "ready".
	 * Adds PCB to the ready queue.
	 * adds PCB to log.
	 * Sets arrival time to current system time.
	 */
	public void run() {
		// TODO
		ProcessControlBlock p;
	
		while(!jobQueue.getQueue().isEmpty()) {
			synchronized (jobQueue) {
		    p = jobQueue.getQueue().remove();
	     
		
		//synchronized (readyQueue) {
		readyQueue.add(p);
		log.addPCB(p);
		p.setArrivalTime(System.currentTimeMillis());
		p.setState("ready");
		if(!readyQueue.isEmpty()) {
		System.out.println(p.printProcessControlBlock());
		//}
		}
		}
		}
	}

	public JobQueue getJobQueue() {
		return jobQueue;
	}

	public Queue<ProcessControlBlock> getReadyQueue() {
		return readyQueue;
	}
	
	

}
