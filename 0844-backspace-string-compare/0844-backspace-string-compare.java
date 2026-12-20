class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int a=0, b=0;
       for(int i =0; i<s.length(); i++){
       a++;
       if(s.charAt(i) != '#'){
        sb1.append(s.charAt(i));
        break;
       }
    }
       for(int i =0; i<t.length(); i++){
       b++;
        if(t.charAt(i) != '#'){
        sb2.append(t.charAt(i));
        break;
       }
    }

       for(int i = a; i<s.length(); i++){
        if(s.charAt(i)=='#' && !sb1.isEmpty())
        sb1.deleteCharAt(sb1.length()-1);
        else if(s.charAt(i)!='#')
        sb1.append(s.charAt(i));
       }
       for(int i = b; i<t.length(); i++){
        if(t.charAt(i)=='#' && !sb2.isEmpty())
        sb2.deleteCharAt(sb2.length()-1);
        else if(t.charAt(i)!='#')
        sb2.append(t.charAt(i));
       }

       return sb1.toString().equals(sb2.toString());
    }
}