class Solution {
    public List<Integer> findAnagrams(String s, String p) {
 
  List <Integer> result=new ArrayList<>();
  int k=p.length();

  if(k>s.length()) return result;

int need[] = new int[26];
int have[]= new int[26];
 
 for(int i=0;i<k;i++){
    need[p.charAt(i) - 'a']++;
     have[s.charAt(i) - 'a']++;

 }
 if(Arrays.equals(need,have))result.add(0);

 for(int i=k;i<s.length();i++){
     have[s.charAt(i) - 'a']++;
    have[s.charAt(i-k) - 'a']--;
     if(Arrays.equals(need,have))result.add(i-k+1);
 }


return result;
        
    }
}