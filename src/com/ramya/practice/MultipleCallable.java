package com.ramya.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MultipleCallable {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(5);

		List<Callable<Integer>> tasks = Arrays.asList(() -> {
			Thread.sleep(2000);
			return 1;
		}, () -> {
			Thread.sleep(5000);
			return 2;
		}, () -> {
			Thread.sleep(5000);
			return 3;
		}, () -> {
			Thread.sleep(3000);
			return 4;
		}, () -> {
//			System.out.println("here");
			Thread.sleep(500);
			System.out.println("Statement1");
			Thread.sleep(500);
			System.out.println("Statement2");
			Thread.sleep(500);
			System.out.println("Statement3");
			Thread.sleep(500);
			System.out.println("Statement4");
			Thread.sleep(500);
			System.out.println("Statement5");
			Thread.sleep(500);
			System.out.println("Statement6");
			Thread.sleep(500);
			System.out.println("Statement7");
			Thread.sleep(500);
			System.out.println("Statement8");
			Thread.sleep(500);
			System.out.println("Statement9");
			Thread.sleep(500);
			System.out.println("Statement10");
			Thread.sleep(500);
			System.out.println("Statement11");
			Thread.sleep(500);
			System.out.println("Statement12");
			return 5;
		}
		
				);
		
		
			try {
				System.out.println(executor.invokeAny(tasks,5500,TimeUnit.MILLISECONDS));
			} catch (TimeoutException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InterruptedException e) {
			    // TODO Auto-generated catch block
			    e.printStackTrace();
		    } catch (ExecutionException e) {
			    // TODO Auto-generated catch block
			    e.printStackTrace();
		    }
			finally {
				System.out.println("Program ends here");
				executor.shutdown();				
			}
			
			
			

//		try {
//			List<Future<Integer>> results = executor.invokeAll(tasks);
////			ListIterator<Future<Integer>> iterator = results.listIterator();
////			while(iterator.hasNext()) {
////				try {
////					System.out.println(iterator.next().get());
////				} catch (ExecutionException e) {
////					// TODO Auto-generated catch block
////					e.printStackTrace();
////				}
////			}
////			for(Future<Integer> result:results) {
////				
////			}
//			results.stream().forEach((result) -> {
//				try {
//					System.out.println(result.get());
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				} catch (ExecutionException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			});
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		finally {
//			System.out.println("Program ends here");
//			executor.shutdown();
//			
//		}

	}

}
