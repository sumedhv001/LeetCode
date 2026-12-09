class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(sb.length()>0){
                int diff=Math.abs(sb.charAt(sb.length()-1)-c);
                if(diff==1||diff==25){
                    sb.deleteCharAt(sb.length()-1);
                }else{
                    sb.append(c);
                }
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
}