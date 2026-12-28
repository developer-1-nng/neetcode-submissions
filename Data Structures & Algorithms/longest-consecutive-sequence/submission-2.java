class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        int longest = 0;
        for (int n : nums) {
            
            if(!mp.containsKey(n)){

                int left = mp.getOrDefault(n-1, 0);
                int right = mp.getOrDefault(n+1, 0);

                int sum = left + right + 1;
                mp.put(n, sum);

                mp.put(n-left, sum);
                mp.put(n+right, sum);

                longest = Math.max(longest, sum);
            }

        }

        return longest;
    }
}