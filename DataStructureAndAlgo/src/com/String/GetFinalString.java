package com.String;

public class GetFinalString {
    public static void main(String[] args) {
        String s="AAWSWS";
        System.out.println(getFinalString(s));
    }

    private static String getFinalString(String s) {
        int index=findSubString(s);
        if(index == -1){
            return s.isEmpty()?"-1": s;
        }
        String prefix= s.substring(0,index);
        String suffix= s.substring(index + 3);
        return getFinalString(prefix+suffix);
    }

    private static int findSubString(String s) {
        String toRemove="AWS";
        int k=3;
        int n=s.length();
        for(int i=0;i<=n-k;i++){
            boolean match=true;
            for(int j=0;j<k;j++){
                if(s.charAt(i+j) != toRemove.charAt(j)){
                    match=false;
                    break;
                }
            }
            if(match)
                return i;
        }
        return -1;
    }
}
