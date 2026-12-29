class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // step 1 : create deque
        Deque<Integer> dq = new ArrayDeque<>();

        int n = nums.length;
        int[] ans = new int[n-k+1];

        for(int i=0;i<n;i++){

            // step2 remove expired elements
            while(!dq.isEmpty() && dq.peekFirst() <= i-k ){
                dq.pollFirst();
            }
            // step3 remove smaller candidate when bigger arrives
            while(!dq.isEmpty() && nums[i] >= nums[dq.peekLast()] ){
                dq.pollLast();
            }
            // step 4 add index current element 
            dq.offerLast(i);

            // step 5 when window is complete
            if(i >= k-1){
                ans[i-k+1] = nums[dq.peekFirst()];
            }
        }

        return ans;
    }
}
