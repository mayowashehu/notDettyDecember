public class ArtRenderer {
    
    public static void main(String[] args){
        char[][] shape= new char [9][9];

        // Fill with background spaces
        for(int index = 0; index < 9; index++){
            for(int col =0; col < 9; col++){
                shape[index][col] = ' ';
            }
        }
    
        // Build the shape
       shape[0][4] = '^';
       shape[1][3] = '/';
       shape[1][5]='\\';
       shape[2][2] ='/';
       shape[2][6]= '\\';
       shape[3][1]='/';
       shape[3][7]='\\';
       shape[4][2]= '-';
       shape[4][3]= '-';
       shape[4][4]= '-';
       shape[4][5]= '-';
       shape[4][6]= '-';
       shape[5][2]='|';
       shape[5][6]='|';
       shape[6][2]='|';
       shape[6][6]='|';
       shape[6][3]='[';
       shape[6][5]=']';
       shape[7][2]= '|';
       shape[7][6] = '|';
       shape[7][3] = '_';
       shape[7][4]='_';
       shape[7][5]='_';

       for(char[]row: shape){
        for(char col: row){
            System.out.print(col);
        }
        System.out.println();
       }

    
    
    }
}
