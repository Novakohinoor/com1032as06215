package ProcessScheduler;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class Scheduler {
	private String schedulerAlgorithm = null;
	private long timeQuantum = 0;
	private boolean quantumExpired = false;
	private Queue<ProcessControlBlock> readyQueue = null;
	private EventLog log = null;
	

	public Scheduler(Queue<ProcessControlBlock> readyQueue, String schedulerAlgorithm, long timeQuantum, EventLog log) {
		this.log = log;
		this.schedulerAlgorithm = schedulerAlgorithm;
		this.timeQuantum = timeQuantum;
		this.readyQueue = readyQueue;
	}

	public String getAlgorithm() {
		return this.schedulerAlgorithm;
	}

	public long getQuantum() {
		return this.timeQuantum;
	}

	public boolean getQuantumExpired() {
		return this.quantumExpired;
	}

	public Queue<ProcessControlBlock> getReadyQueue() {
		return readyQueue;
	}

	/**
	 * Method to add a pcb to ready queue. 
	 * 
	 * @param PCB
	 */
	public synchronized void addToReadyQueue(ProcessControlBlock PCB) {
		getReadyQueue().add(PCB);
	}

	/**
	 * Method to run algorithm corresponding to what the runtime arguments specify.
	 * @throws InterruptedException 
	 */
	public int runAlgorithm() throws InterruptedException {
		if (getAlgorithm().equalsIgnoreCase("FCFS")) {
			FCFS();
			return 1;
		} else if (getAlgorithm().equalsIgnoreCase("RR")) {
			RR();
			return 2;
		} else if (getAlgorithm().equalsIgnoreCase("Priority")) {
			priorityScheduling();
			return 3;
		}
		return -1;
	}
	
	public void priorityScheduling() {
		// TODO
		PriorityQueue<ProcessControlBlock> priorityQueue =
		        new PriorityQueue<>(Comparator.comparingInt(ProcessControlBlock::getPriority).reversed()); // Highest priority first
		 
		        priorityQueue.addAll(readyQueue);
		        
		    
		    if (!priorityQueue.isEmpty()) {
		        ProcessControlBlock pcb = priorityQueue.remove();
		        readyQueue.remove(pcb);
		        CPU cpu = new CPU(pcb, log); 
		        cpu.start();
		        System.out.println(pcb.getPID() + ": Running");
		        try {
		            cpu.join();  
		            System.out.println(pcb.getPID() + ": Complete, Context Switches: " +
							pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult() + ", ExecutionTime: " + pcb.getExecutionTime());
					//log.addPCB(PCB);
					log.add(pcb.getPID() + ": Complete, Context Switches: " +
							pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult());
		        } catch (InterruptedException e) {
		            e.printStackTrace();
		        }
		        log.getCompletionLog();  
		    } 
	}

	/**
	 * First Come First Served algorithm.
	 */
	public void FCFS() {
		// TODO
		if(!readyQueue.isEmpty()){
		ProcessControlBlock pcb = readyQueue.remove();
		CPU cpu = new CPU(pcb,log); 
		cpu.start();
		System.out.println(pcb.getPID() + ": Running");
		 try {
	            cpu.join(); 
	            System.out.println(pcb.getPID() + ": Complete, Context Switches: " +
						pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult() + ", ExecutionTime: " + pcb.getExecutionTime());
				//log.addPCB(PCB);
				log.add(pcb.getPID() + ": Complete, Context Switches: " +
						pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult());
				
			
	        } catch (InterruptedException e) {
	        }
		 log.getCompletionLog();
	}
	}

	/**
	 * Round Robin algorithm.
	 * @throws InterruptedException 
	 */
	public void RR() throws InterruptedException {
		// TODO
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(!readyQueue.isEmpty()){
			ProcessControlBlock pcb = readyQueue.remove();
			CPU cpu = new CPU(pcb,log); 
			cpu.start();
			System.out.println(pcb.getPID() + ": Running");
			if(pcb.getCPUBurstTime() > timeQuantum) {

				pcb.setQuantumExpired(true);
				pcb.setQuantumTime(timeQuantum);
				System.out.println(pcb.getPID() + ": Quantum Exceeded");
				pcb.setCPUBurstTime(pcb.getCPUBurstTime() - timeQuantum);
				readyQueue.add(pcb);
				cpu.join();
				quantumExpired = true;
		}
			else {
				pcb.setQuantumExpired(false);
				cpu.join();
				
				quantumExpired = false;
				System.out.println(pcb.getPID() + ": Complete, Context Switches: " +
						pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult() + ", ExecutionTime: " + pcb.getExecutionTime());
				//log.addPCB(PCB);
				log.add(pcb.getPID() + ": Complete, Context Switches: " +
						pcb.getContextSwitches() + ", Output: " + pcb.getPCBResult());
				
				log.getCompletionLog();
				
			}
		}

	}
}
