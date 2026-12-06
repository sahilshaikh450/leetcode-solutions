class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k=s1.length();

   if(k>s2.length())return false;
         int need[] = new int[26];
         int have[]=new int[26];

          for(int i=0;i<k;i++){
              need[s1.charAt(i) -'a']++;
              have[s2.charAt(i) -'a']++;

           
          }
         if(Arrays.equals(need,have))return true;
             for(int i=k;i<s2.length();i++){
              have[s2.charAt(i) -'a']++;
              have[s2.charAt(i-k) - 'a']--;
      if(Arrays.equals(need,have))return true;
             }
             return false;

    }
}