class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        int arr[]=new int[nums.length-k+1];
        for(int i=0; i<k; i++){
            pq.add(new Pair(nums[i],i));
        }
        arr[0]=pq.peek().val;
        for(int i=k; i<nums.length; i++){
            while(pq.size()>0 && pq.peek().idx<=(i-k)){
                pq.remove();
            }
            pq.add(new Pair(nums[i], i));
            arr[i-k+1]=pq.peek().val;
        }
        return arr;
    }
    public static class Pair implements Comparable<Pair>{
        int val, idx;
        public Pair(int val, int idx){
            this.val=val;
            this.idx=idx;
        }
        @Override
        public int compareTo(Pair p2){
            return p2.val-this.val;
        }
    }
}