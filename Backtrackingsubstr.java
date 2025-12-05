public class Backtrackingsubstr {
    public static void findsubstring(String str,int index,String current)
    {
        if(index==str.length())
        {
            System.out.println(current);
            return;
            
        }
        findsubstring(str, index+1, current+str.charAt(index));
        findsubstring(str, index+1, current);
    }
    public static void main(String args[])
    {
        String str="ABC";
        findsubstring(str, 0, "");
    }
}
