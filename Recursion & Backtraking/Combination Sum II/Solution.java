import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        findUniqueCombinationSum(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
    private void findUniqueCombinationSum(int ind,int[] arr,int target,List<List<Integer>> ans,List<Integer> ds){
        if(ind == arr.length){
            if(target == 0) ans.add(new ArrayList<>(ds));
            return;
        }

        if(arr[ind] <= target){
            ds.add(arr[ind]);
            findUniqueCombinationSum(ind+1,arr,target-arr[ind],ans,ds);
            ds.remove(ds.size()-1);
        }

        int next = ind + 1;

        while (next < arr.length && arr[next] == arr[ind]) {
            next++;
        }
        findUniqueCombinationSum(next,arr,target,ans,ds);
    }
}