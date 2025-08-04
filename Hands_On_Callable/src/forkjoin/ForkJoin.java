package forkjoin;

import java.util.concurrent.RecursiveTask;

public class ForkJoin extends RecursiveTask<Long> {
	private final int end;
	private final int start;
	private final int[] nums;
	private static final int THRESHOLD = 10;
	public ForkJoin(int[] n, int s, int e) {
		nums = n;
		start = s;
		end = e;
	}
	public Long compute() {
		int length = end - start;
		if(length <= THRESHOLD) {
			long sum = 0;
			for(int i = start; i<end;i++) {
				sum += nums[i];
			}
			return sum;
		}
		int mid = start + length/2;
		ForkJoin left = new ForkJoin(nums,start,mid);
		ForkJoin right = new ForkJoin(nums,mid,end);
		left.fork();
		long rightResult = right.compute();
		long leftResult = left.join();
		
		return leftResult + rightResult;
		
	}
}
