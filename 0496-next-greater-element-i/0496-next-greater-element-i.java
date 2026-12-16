class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack <Integer> st = new Stack<>();
        Map<Integer,Integer> nextG = new HashMap<>();
        // next greater ke liye nums 2 ka 
        for(int i = nums2.length-1; i>=0; i--){
            int num = nums2[i];
            while(!st.isEmpty()&& st.peek()<= num){
                st.pop();
            }
            nextG.put(num, st.isEmpty()?-1:st.peek());
            st.push(num);
        }
        int ans [] = new int [nums1.length];
         for(int i =0; i<nums1.length; i++){
            ans[i] = nextG.get(nums1[i]);
         }
         return ans;

    }
}