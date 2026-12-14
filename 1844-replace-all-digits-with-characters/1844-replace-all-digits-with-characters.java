class Solution {
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();
        for(int i=0;i<ch.length;i++){
            if(i%2!=0){
                int num = ch[i]-'0';
                ch[i]=(char)((int)(ch[i-1])+num);
            }
        }
        return new String(ch);
    }
}