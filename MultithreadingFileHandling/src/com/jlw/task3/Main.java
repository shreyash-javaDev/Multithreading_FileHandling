package com.jlw.task3;

import java.io.File;

public class Main {

	public static void main(String[] args) {
		System.out.println(System.getProperty("user.dir"));
		
		System.out.println("Current Directory: " + System.getProperty("user.dir"));
		
		File outputDir = new File("output");

        if (!outputDir.exists()) {
            outputDir.mkdir();
        }
		
		String [] inputFiles = {
				 "input/file1.txt",
	                "input/file2.txt",
	                "input/file3.txt"		
		};
		
		Thread[] threads = new Thread[inputFiles.length];
		

		 for (int i = 0; i < inputFiles.length; i++) {

	            String outputFile =
	                    "output/output_file"
	                            + (i + 1)
	                            + ".txt";

	            ProcessingTask task =
	                    new ProcessingTask(
	                            inputFiles[i],
	                            outputFile);

	            threads[i] =
	                    new Thread(
	                            task,
	                            "Thread-" + (i + 1));

	            threads[i].start();
		 }

	        for (Thread thread : threads) {

	            try {
	                thread.join();
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }

	        LoggerUtil.log(
	                "All files processed successfully.");
	}

}
