import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        findSubsets(0,nums,ans,new ArrayList<>());
        return ans;
    }
    private void findSubsets(int ind,int[] arr,List<List<Integer>> ans,List<Integer> ds){
        if(ind == arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }

        ds.add(arr[ind]);
        findSubsets(ind+1,arr,ans,ds);
        ds.remove(ds.size()-1);
        
        int next = ind+1;
        while(next<arr.length && arr[next]==arr[ind]) next++;
        findSubsets(next,arr,ans,ds);
    }
}