package forkjoin;

import java.util.concurrent.ForkJoinPool;

public class Main {
	public static void main(String[] args) {
		int[] nums = new int[100];
		for(int i=0;i<nums.length;i++) {
			nums[i] = i+1;
		}
		ForkJoinPool pool = new ForkJoinPool();
		ForkJoin f =new ForkJoin(nums,0,100);
		long result = pool.invoke(f);
		System.out.println(result);
		
	}
}
