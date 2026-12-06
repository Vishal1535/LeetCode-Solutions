class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0 && t.length()!=0)
        return true;
        if(s.length()== 0&& t.length()==0)
    return true;
        
         int ptr2=0;
    for(int i=0;i<t.length();i++){
      char ch=t.charAt(i);
      if(ch==s.charAt(ptr2)){
        ptr2++;
      }
      if(ptr2==s.length())
      return true;
    }
    return false;
    }
}