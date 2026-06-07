package com.jlw.task3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ProcessingTask implements Runnable {

	private String inputFile;
	 private String outputFile;
	 
	public ProcessingTask (String inputFile , String outputFile) {
		this.inputFile=inputFile;
		this.outputFile = outputFile;
	}
	 
	
	@Override
	public void run() {
		LoggerUtil.log(Thread.currentThread().getName()+"started processing"+inputFile);
		
		 try (
	                BufferedReader reader =
	                        new BufferedReader(
	                                new FileReader(inputFile));

	                BufferedWriter writer =
	                        new BufferedWriter(
	                                new FileWriter(outputFile))
	                        )
		 {
			 
		 String line;
		 
		 while((line=reader.readLine())!=null) {
			 String processedData = line.toUpperCase();
			 writer.write(processedData);
			 writer.newLine();
		 }
		 
		 LoggerUtil.log(Thread.currentThread().getName() + "Completed processing "+ inputFile);
		 
		
		 }
		 catch(IOException e) {
			 
			  LoggerUtil.log(
	                    "Error processing "
	                            + inputFile
	                            + " : "
	                            + e.getMessage());
		 }
	}
}




