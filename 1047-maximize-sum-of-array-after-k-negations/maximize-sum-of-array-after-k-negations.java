class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> heap=new PriorityQueue<>();
        for(int t:nums){
            heap.offer(t);
        }
        while(k-- > 0){
            heap.offer(-heap.poll());
        }
        int sum=0;
        for(int p:nums){
            sum+=heap.poll();
        }
        return sum;
    }
}