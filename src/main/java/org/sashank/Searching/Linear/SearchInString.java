package org.sashank.Searching.Linear;

public class SearchInString {
    public static void main(String[] args) {
        String name="sash";
        char target='s';
        System.out.println(search(name,target));
    }
    static boolean search(String str,char target){
        if(str.length()==0){
            return false;
        }
        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
        return false;
    }

    static boolean search2(String str,char target){
        if(str.length()==0){
            return false;
        }
        for(char ch : str.toCharArray()){
            if(ch==target){
                return true;
            }

        }return false;
    }
    static int linearsearinrange(int[] arr, int target,int start,int end){
        if(arr.length==0){
            return -1;
        }
        for(int index=start;index<end;index++){
            int element=arr[index];
            if(element==target) {
                return index;
            }
        }return -1;

    }
    static int[] searchin2D(int [][] arr, int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }
            }
        }return new int[]{-1,-1};
    }
}
