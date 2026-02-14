package org.sashank.Recurssion;

public class SkipAchar {
    public static void main(String[] args) {
        String str="abbacafa";
        char skip='a';
        String a=skipChar(str,skip);
        System.out.println(a);
    }
    static String skipChar(String str,char skip){
        if(str.isEmpty()){
            return "";
        }
        char ch=str.charAt(0);
        if(ch==skip){
            return skipChar(str.substring(1),skip);
        }
        else{
            return ch+skipChar(str.substring(1),skip);
        }


    }

}
