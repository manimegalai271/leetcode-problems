class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        Map<Integer,Integer> freq = new HashMap<>();
        for(int i = 0;i < nums.length;i++)
        {
            if(!freq.containsKey(nums[i]))
            {
                freq.put(nums[i],0);
            }
            freq.put(nums[i],freq.get(nums[i]) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)-> freq.get(b) - freq.get(a));
        for(int key:freq.keySet())
        {
            pq.add(key);
        }
        int idx = 0;
        while(idx < k && !pq.isEmpty())
        {
            ans[idx++] = pq.poll();
        }
        return ans;
    }
}