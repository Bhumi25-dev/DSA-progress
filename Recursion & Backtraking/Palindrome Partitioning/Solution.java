import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        findSubstring(0,s,ans,new ArrayList<>());
        return ans;
    }
    private void findSubstring(int start,String s,List<List<String>> ans, List<String> ds){
        if(start==s.length()){
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int end=start;end<s.length();end++){
            if(isPalindrome(s,start,end)){
                ds.add(s.substring(start,end+1));
                findSubstring(end+1,s,ans,ds);
                ds.remove(ds.size()-1);
            }
        }


    }
    private boolean isPalindrome(String s,int start,int end){
        if(s.length()==1) return true;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
}