class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        if(m>n) return ans ;
        int count [] = new int [26];
        for(int i = 0; i<m; i++){
            count[p.charAt(i)-'a']++;
        }
        for(int i = 0; i<n; i++){
            count[s.charAt(i)-'a']--;

            if(i>=m){
                count[s.charAt(i-m)-'a']++;
            
            }

            if(i>=m-1){
                boolean valid = true;
                for(int j = 0; j<26; j++){
                    if(count[j]!=0){
                        valid = false;
                        break;
                    }
                }
                if(valid){
                    ans.add(i-m+1);
                }
            }
        }
        return ans ;
        
    }
}