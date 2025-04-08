package task1;

import java.util.*;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader; 

public class TaskOne {
    
    // store all the output in this ArrayList for testing purposes
    private static final List<String> bufferOutput = new ArrayList<>();
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TaskOne taskA = new TaskOne();
            
            System.out.println("Enter commands: cat, sort, uniq, wc or | ");
            while (true) {
                System.out.print(">> ");
                String input = scanner.nextLine().trim();
                try {
                    taskA.executeCommands(input);
                    bufferOutput.forEach(System.out::println);
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                } finally {
                    bufferOutput.clear();
                }
            }
        }
    }
    // To be completed
    public void executeCommands(String inputString) {
    	if(inputString.isEmpty()) {
    		throw new IllegalArgumentException();
    	}
    
     
     
     if(inputString.substring(0,4).equals("uniq") || inputString.contains("uniq")) {
    	
    }
    if (!(inputString.contains("wc") || inputString.contains("sort") || inputString.contains("uniq") || inputString.contains("cat"))){
    	System.out.println("The command entered is invlad, please try again");
    	throw new IllegalArgumentException();
    }
    
    
    String regex = "\\s+";
    String [] input = inputString.split(regex);
    String filename = "";
    if (input[1].equals("-1")) {
    	filename = input[2];
    }
    else {
    	filename = input[1];
    }
    	
    switch (input[0]) {
    case "cat" :
    	cmdCat(filename);
    	break;
    case "sort" :
    	cmdSort(filename,false);
    	break;
    case "wc" :
    	if (input[1].equals("-1")) {
	    	cmdWc2(filename,false);
	    	}
	    	else {
             cmdWc(filename,false);
	    	}
    	break;
    case "uniq" :
        cmdUniq(filename,false);
    }
    if (input.length > 2) {
    for (int i = 2; i < input.length - 1; i++) {
    	if (input[i].equals("-1")) {
    		continue;
    	}
    	if (input[i].equals("|"))	{
    		switch (input[i+1]) {
    	    case "cat" :
    	    	cmdCat(filename);
    	    	break;
    	    case "sort" :
    	    	cmdSort(filename,true);
    	    	break;
    	    case "wc" :
    	    	if (input[i+2].equals("-1")) {
    	    	cmdWc2(filename,true);
    	    	}
    	    	else {
                 cmdWc(filename,true);
    	    	}
    	    	break;
    	    case "uniq" :
    	        cmdUniq(filename,true);
    	    }	
    	}
    }
    }
}
    private void cmdCat (String filename) {
    	File myfile = new File(filename);
   	 try {
   	 FileReader fr = new FileReader(myfile);
   	 BufferedReader reader = new BufferedReader(fr);
   	 String line;
   	 while((line = reader.readLine()) != null) {
   		 bufferOutput.add(line);
   	 }
   	 reader.close();
   	 }
   	 catch(Exception e){
   		 
   		 System.out.println(filename + " is not a valid file");
   		 throw new IllegalArgumentException();
   	 }
    }
    private void cmdSort (String filename, boolean pipeline) {
    	if (!pipeline) {
    	File myfile = new File(filename);
   	 try {
   	 FileReader fr = new FileReader(myfile);
   	 BufferedReader reader = new BufferedReader(fr);
   	 String line;
   	 while((line = reader.readLine()) != null) {
   		 bufferOutput.add(line);
   	 }
   	 reader.close();
   	 }
   	 catch(Exception e){
   		 
   		 System.out.println(filename + " is not a valid file");
   		 throw new IllegalArgumentException();
   	 }
   	 String temp = "";
   	 for (int i = 0; i < bufferOutput.size(); i++) { //bubble sort because its ez
   		 for(int j = 0; j < bufferOutput.size() - i; j++) {
   			 if(j+1 < bufferOutput.size()) {
   		 if(bufferOutput.get(j).compareTo(bufferOutput.get(j+1)) > 0) {
   			 temp = bufferOutput.get(j);
   			 bufferOutput.set(j, bufferOutput.get(j+1));
   			 bufferOutput.set(j+1, temp);
   	   }
   	 }
      }
    }
    	}
    	else {
    		 String temp = "";
    	   	 for (int i = 0; i < bufferOutput.size(); i++) { //bubble sort because its ez
    	   		 for(int j = 0; j < bufferOutput.size() - i; j++) {
    	   			 if(j+1 < bufferOutput.size()) {
    	   		 if(bufferOutput.get(j).compareTo(bufferOutput.get(j+1)) > 0) {
    	   			 temp = bufferOutput.get(j);
    	   			 bufferOutput.set(j, bufferOutput.get(j+1));
    	   			 bufferOutput.set(j+1, temp);
    	   	   }
    	   	 }
    	      }
    	    }
    	}
    }
    private void cmdUniq (String filename, boolean pipeline) {
    	if (!pipeline) {
    	 File myfile = new File(filename);
    	 try {
    	 FileReader fr = new FileReader(myfile);
    	 BufferedReader reader = new BufferedReader(fr);
    	 String line;
    	 while((line = reader.readLine()) != null) {
    		 bufferOutput.add(line);
    	 }
    	 reader.close();
    	 }
    	 catch(Exception e){
    		 
    		 System.out.println(filename + " is not a valid file");
    		 throw new IllegalArgumentException();
    	 }
    	 for (int i = 0; i < bufferOutput.size() - 1; i++) {
    		 if(bufferOutput.get(i).equals(bufferOutput.get(i+1))){
    			 bufferOutput.remove(i+1);
    			 i--;
    		 }
     }
    	}
    	else {
        	 for (int i = 0; i < bufferOutput.size() - 1; i++) {
        		 if(bufferOutput.get(i).equals(bufferOutput.get(i+1))){
        			 bufferOutput.remove(i+1);
        			i--;
        		 }
        		
         }
    	}
    }
    private void cmdWc (String filename, boolean pipeline) {
    	////3gefweygfyi
    	if(!pipeline) {
    		int newlinecount = 0;
    		int newwordcount = 0;
    		int bytecount = 0;
    		String regex = "\\s";
    		try {
    		 File myfile = new File(filename);
    		 FileReader fr = new FileReader(myfile);
        	 BufferedReader reader = new BufferedReader(fr);
        	 String line;
        	 while((line = reader.readLine()) != null) {
        		 bufferOutput.add(line);
        	 }
        	 reader.close();
        	 }
        	 catch(Exception e){
        		 System.out.println(filename + " is not a valid file");
        		 throw new IllegalArgumentException();
        	 }
    		try {
    		  for (String s : bufferOutput) {
            	  newlinecount++;
            	  String[] array = s.split(regex);
            	  byte[] bytes = s.getBytes("UTF-8");
                  bytecount += bytes.length;
            	  for(String y: array) {
            		  newwordcount++;
            	  }
              }
    		  bufferOutput.clear();
    		 String OUTPUT = String.valueOf(newlinecount) + " " + String.valueOf(newwordcount)
    		 + " " + String.valueOf(bytecount);
    		 bufferOutput.add(OUTPUT);
    		}
    		catch (Exception e) {
    			
    		}
    	}
    	else {
    		int newlinecount = 0;
    		int newwordcount = 0;
    		int bytecount = 0;
    		String regex = "\\s";
    		try {
    		  for (String s : bufferOutput) {
            	  newlinecount++;
            	  String[] array = s.split(regex);
            	  byte[] bytes = s.getBytes("UTF-8");
                  bytecount += bytes.length;
            	  for(String y: array) {
            		  newwordcount++;
            	  }
              }
    		  bufferOutput.clear();
    		 String OUTPUT = String.valueOf(newlinecount) + " " + String.valueOf(newwordcount)
    		 + " " + String.valueOf(bytecount);
    		 bufferOutput.add(OUTPUT);
    		}
    		catch (Exception e) {
    			
    		}

    	}
    	}
    
 private void cmdWc2 (String filename, boolean pipeline ) {
	 if(!pipeline) {
		int newlinecount = 0;
		File myfile = new File(filename);
   	 try {
   	 FileReader fr = new FileReader(myfile);
   	 BufferedReader reader = new BufferedReader(fr);
   	 String line;
   	 while((line = reader.readLine()) != null) {
   		 bufferOutput.add(line);
   	 }
   	 reader.close();
   	 }
   	 catch(Exception e){
   		 
   		 System.out.println(filename + " is not a valid file");
   		 throw new IllegalArgumentException();
   	 }
   	 for (String s : bufferOutput) {
   		 newlinecount++;
   	 }
   	 bufferOutput.clear();
   	 String output = String.valueOf(newlinecount);
   	bufferOutput.add(output);
	 }
	 else {
		 int newlinecount = 0;
		 for (String s : bufferOutput) {
	   		 newlinecount++;
	   	 }
	   	 bufferOutput.clear();
	   	 String output = String.valueOf(newlinecount);
	   	bufferOutput.add(output);
	 }
    }
   

    // more methods can be added 

    
    public List<String> getCommandOutput() {
    	
        return new ArrayList<>(bufferOutput);
    }
}