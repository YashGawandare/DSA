class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            Set<Character> rowSet=new HashSet<>();
        for(int j=0;j<m;j++){
            if(board[i][j]!='.'){
            if(rowSet.contains(board[i][j])){
                return false;
            }
            }
            rowSet.add(board[i][j]);
        }
        }
        for(int i=0;i<m;i++){
            Set<Character> colSet=new HashSet<>();

         for(int j=0;j<n;j++){
            if(board[j][i]!='.'){
            if(colSet.contains(board[j][i])){
                return false;
            }
            }
           colSet.add(board[j][i]);
        }
        }
        for(int boxRow=0;boxRow<9;boxRow+=3){
            for(int boxCol=0;boxCol<9;boxCol+=3){
                Set<Character> box =new HashSet<>();
                for(int i=0;i<3;i++){
                    for(int j=0;j<3;j++){
                        char ch = board[boxRow+i][boxCol+j];
                        if(ch!='.'){
                            if(box.contains(ch)){
                                return false;
                            }
                        }
                        box.add(ch);
                    }
                }

            }
        }
    return true;
    }
}