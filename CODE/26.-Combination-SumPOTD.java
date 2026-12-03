class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list=new ArrayList<>();
        rec(0,candidates,list,new ArrayList<>(),target);
        return list;
    }
    static void rec(int ind,int[] arr,List<List<Integer>> list,List<Integer> al,int target){
        if(target==0){
            List<Integer> dl=new ArrayList<>(al);
            list.add(dl);
            return;
        }
        if(ind==arr.length){
            return;
        }
        if(target<0){
            return;
        }
        al.add(arr[ind]);
        rec(ind,arr,list,al,target-arr[ind]);
        al.remove(al.size()-1);
        rec(ind+1,arr,list,al,target);
    }
}