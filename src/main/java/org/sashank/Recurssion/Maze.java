package org.sashank.Recurssion;

public class Maze {
    public static void main(String[] args) {
        int c=maze(3,3);
        System.out.println(c);
//        path("",3,3);

        boolean board[][]={{true,false,true},
                {true,true,false},
                {true,true,true}};

        pathRestrict("",0,0,board);
    }
    static int maze(int row,int col){
        if(row==1||col==1){
            return 1;
        }
        else{
            int left=maze(row-1,col);
            int right=maze(row,col-1);
            return  left+right;
        }
    }

    static  void path(String p,int row,int col){
        if(row==1&& col==1){
            System.out.println(p);
            return;
        }
        if(row>1){
            path(p+'D',row-1,col);

        }
        if(col>1){
            path(p+'R',row,col-1);
        }

        //if diagonal also should be included
//        if(row>1&&col>1){
//            path(p+'D',row-1,col-1);
//        }
    }

    static void pathRestrict(String p,int row,int col,boolean maze[][]){
        if(row==maze.length-1 && col==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[row][col]){
            return;
        }
        if(row<maze.length-1){
            pathRestrict(p+'D',row+1,col,maze);

        }
        if(col<maze[0].length-1){
            pathRestrict(p+'R',row,col+1,maze);
        }
    }

}
