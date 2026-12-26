class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        long value = 1;
        for(int row = 1; row <= rowIndex; row++)
        {
            value *= (rowIndex - row + 1);
            value /= row;
            ans.add((int)value);
        }
        return ans;
    }
}