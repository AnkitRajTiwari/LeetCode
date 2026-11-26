class Solution {
    public List<Integer> majorityElement(int[] nums) {
        /// create a hashmap 
        Map<Integer,Integer> map=new HashMap<>();

        /// put into map
        for(int i=0; i< nums.length;i++)
        {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        
        List<Integer> list=new ArrayList<>();
        int frequency=nums.length/3;

        //// since map single entry we have to check so use Map.Entry
        for(Map.Entry<Integer,Integer> entry: map.entrySet())
        {
            int element=entry.getKey();
            int count=entry.getValue();

            //check 
            if(count> frequency)
            {
                list.add(element);
            }
        }
        return list;
    }
}