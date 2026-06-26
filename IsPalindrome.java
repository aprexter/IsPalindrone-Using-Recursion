package Recursion.Palindrome;

public class IsPalindrome {
    public static boolean checkPalindrome(String pal,int s,int e){
//        if(s==e || s==e+1){
//            if(pal.charAt(s)==pal.charAt(e)){
//                return true;
//            }
//        }
//        if(s<=e){
//            return checkPalindrome(pal, s + 1, e - 1);
//        }
//        return false;


        //another way

        if(s>=e){
            return true;
        }
        return pal.charAt(s)==pal.charAt(e) && checkPalindrome(pal,s+1,e-1);

    }
    public static void main(String[] args) {
        String pal="abcdaadcba";
        if(checkPalindrome(pal,0,pal.length()-1)){
            System.out.println("It's Palindrome");
        }
    }
}
