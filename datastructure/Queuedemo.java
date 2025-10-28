package org.ictkerala.datastructure;

import java.util.LinkedList;
import java.util.Queue;

public class Queuedemo {

	public static void main(String[] args) {
		Queue<Integer> q=new LinkedList<>();
		q.add(67);
		q.add(55);
		q.add(66);
		System.out.println(q);
		q.remove();
		System.out.println(q);
		q.add(88);
		System.out.println(q.poll());
		System.out.println(q.remove(79));
		System.out.println(q);
		

	}

}
