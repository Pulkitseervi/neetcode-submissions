class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] m1=new int[300];
        int[] m2=new int[300];
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);

            if(m1[a]!=0 && m1[a]!=b){
                return false;
            }
            if(m2[b]!=0 && m2[b]!=a){
                return false;
            }
            m1[a]=b;
            m2[b]=a;
        }
        return true;
    }
}