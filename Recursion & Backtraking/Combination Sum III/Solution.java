import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombinationSum(1,n,k,ans,new ArrayList<>());
        return ans;
    }
    private void findCombinationSum(int ind,int target,int limit,List<List<Integer>> ans,List<Integer> ds){
        if(target==0 && limit==0){
            ans.add(new ArrayList<>(ds));
        }

        if(limit==0 || ind>9) return;

        if(limit>0){
            if(ind<=target){
                ds.add(ind);
                findCombinationSum(ind+1,target-ind,limit-1,ans,ds);
                ds.remove(ds.size()-1);
            }
            findCombinationSum(ind+1,target,limit,ans,ds);
        }
    }
}