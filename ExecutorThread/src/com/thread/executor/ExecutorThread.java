package com.thread.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorThread {

	  public static void main(String[] args) throws InterruptedException {
	ExecutorService executorService=Executors.newCachedThreadPool();
	
		
	
	for(int i=0;i<=100;i++) {
		int taskId=i;
		executorService.submit(()->{
			System.out.println("Executor Thraed # "+taskId+" on "+Thread.currentThread().getName());
			
		});
		Thread.sleep(2000);
	}
}
	
}
