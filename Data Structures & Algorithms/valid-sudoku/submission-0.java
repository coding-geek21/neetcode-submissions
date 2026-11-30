class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        HashSet<Character>[] rows=new HashSet[9];
        HashSet<Character>[] cols=new HashSet[9];
        HashSet<Character>[][] boxes=new HashSet[3][3];

        for(int i=0;i<9;i++){
            rows[i]=new HashSet<>();
            cols[i]=new HashSet<>();
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                boxes[i][j]=new HashSet<>();
            }
        }

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j] != '.'){
                    if(rows[i].contains(board[i][j])){
                        return false;
                    }else{
                        rows[i].add(board[i][j]);
                    }
                }
            }
        }

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[j][i] != '.'){
                    if(cols[i].contains(board[j][i])){
                        return false;
                    }else{
                        cols[i].add(board[j][i]);
                    }
                }
            }
        }


        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j] != '.'){
                    if(boxes[i/3][j/3].contains(board[i][j])){
                        return false;
                    }else{
                        boxes[i/3][j/3].add(board[i][j]);
                    }
                }
            }
        }



        return true;

    }
}