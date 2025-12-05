public class Backtrackingstr {
    public static void substringtrace(String str,String ans) 
    {
        if(str.length()==0)
        {
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++)
        {
            char s=str.charAt(i);
            String res=str.substring(0,i)+str.substring(i+1);
            substringtrace(res,ans+s);
        }
    }
    public static void main(String[] args) {
        String str="ABC";
        substringtrace(str,"");
    }
}