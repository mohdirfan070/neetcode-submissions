class Solution {
    public boolean isValidSudoku(char[][] board) {

        // The formula is for Grid row and  Grid col
        // (i / 3 )* 3 + (j / 3)


        Set<String> set = new HashSet<>();
        boolean isValid = true;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
               char num = board[i][j];

            if(num == '.') continue;

            String row = num + " in row " + i; 
            String col = num + " in col " + j; 
            String grid = num + " in grid " + (i / 3 )* 3 + (j / 3); 

            if( !set.add(row) || !set.add(col) || !set.add(grid) ){
                isValid = false;
            }            
            }
        }

        return isValid;
    }
}
