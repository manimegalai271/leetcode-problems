class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length())
        {
            return false;
        }
        Map<Character,Integer> need = new HashMap<>();
        for(int i = 0;i < s1.length();i++)
        {
            if(!need.containsKey(s1.charAt(i)))
            {
                need.put(s1.charAt(i),0);
            }
            need.put(s1.charAt(i),need.get(s1.charAt(i)) + 1);
        }
        Map<Character,Integer> have = new HashMap<>();
        int left = 0;
        int right = 0;
        while(right < s2.length())
        {
            if(!need.containsKey(s2.charAt(right)))
            {
                right++;
                left = right;
                have.clear();
                continue;
            }
            if(!have.containsKey(s2.charAt(right)))
            {
                have.put(s2.charAt(right),0);
            }
            have.put(s2.charAt(right),have.get(s2.charAt(right)) + 1);
            while(have.get(s2.charAt(right)) > need.get(s2.charAt(right)))
            {
                have.put(s2.charAt(left),have.get(s2.charAt(left)) - 1);
                left++;
            }
            if(right - left + 1 == s1.length())
            {
                return true;
            }
            right++;
        }
        return false;
    }
}