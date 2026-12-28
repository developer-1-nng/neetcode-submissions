class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();
        
        for(int r = 0; r < 9 ; r++){
            for(int c = 0; c < 9; c++){

                char cell = board[r][c];

                if(cell == '.'){
                    continue;
                }
                if(
                    !seen.add(cell +" in row "+ r) ||
                    !seen.add(cell + " in col"+ c) || 
                    !seen.add(cell + " in box " + r/3 + "-" + c/3)
                ){
                    return false;
                }
            }
        }

        return true;
    }
}
