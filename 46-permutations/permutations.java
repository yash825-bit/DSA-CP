class Solution {
    public List<List<Integer>> permute(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i : nums)arr.add(i);

        List<List<Integer>> ans = new ArrayList<>();

        solve(arr, ans, new ArrayList<>());

        return ans;
    }
    private static void solve(ArrayList<Integer> arr, List<List<Integer>> ans, List<Integer> lst)
    {
        if(arr.size()==0)
        {
            ans.add(new ArrayList<>(lst));
            return;
        }
        for(int i = 0; i < arr.size(); i++)
        {
            int num = arr.get(i);
            lst.add(num);
            arr.remove(i);

            solve(arr, ans, lst);

            lst.remove(lst.size()-1);
            arr.add(i, num);
        }
    }
}