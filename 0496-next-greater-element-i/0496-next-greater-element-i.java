class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[]= new int[nums1.length];
 for(int i=0;i<nums1.length;i++){
    ans[i]=-1;
 
 int pos=0;

 while(nums2[pos] != nums1[i]){
    pos++;
 }
 for(int j=pos+1;j<nums2.length;j++){
    if(nums2[j]>nums1[i]){
        ans[i]=nums2[j];
        break;
    }
 }
 }
return ans;
    }
}