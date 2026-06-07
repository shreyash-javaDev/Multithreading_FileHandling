package com.jlw.task3;

import java.time.LocalDateTime;

public class LoggerUtil {

	public static synchronized void log(String mgs) {
		System.out.println("[" + LocalDateTime.now()+"]"+mgs);
	}
	
}
