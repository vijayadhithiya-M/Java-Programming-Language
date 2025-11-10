package java_Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Example {

	public static void main(String[] args) {
		
		Queue<Integer> qu = new ArrayBlockingQueue<>(5);
		qu.offer(10);
		qu.offer(20);
		qu.offer(30);
		qu.offer(40);
		qu.offer(50);
		qu.offer(60); // No Exception
//		qu.add(10);
//		qu.add(20);
//		qu.add(30);
//		qu.add(40);
//		qu.add(50);
//		qu.add(60); // Throw Exception
System.out.println(qu);
	}

}
