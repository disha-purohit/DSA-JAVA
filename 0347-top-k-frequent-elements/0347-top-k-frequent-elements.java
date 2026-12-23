class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ;  i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) +1);
        }
            PriorityQueue<int[]> pq = new PriorityQueue<>((a , b) -> Integer.compare(a[1] , b[1]));
            for(int num : map.keySet()){
                int freq = map.get(num);
                pq.add(new int[] { num , freq});
                if(pq.size() > k){
                    pq.poll();
                }
            }
            int [] ans = new int[k];
            int index = 0 ;
            while( !pq.isEmpty()){
                ans[index] = pq.poll()[0];
                index++;
            }       
            return ans;
    }
}