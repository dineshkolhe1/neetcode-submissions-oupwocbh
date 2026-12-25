class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0;i<numRows;i++){

            List<Integer> currentRow = new ArrayList<>();

            currentRow.add(1);

            for(int j = 1;j<i;j++){
                int sum = result.get(i-1).get(j-1) + 
                          result.get(i-1).get(j);

                currentRow.add(sum);          
            }
            if(i > 0){
                currentRow.add(1);
            }
            result.add(currentRow);
        }
        return result;
    }
}