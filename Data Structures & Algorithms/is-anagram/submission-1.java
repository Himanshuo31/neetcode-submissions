class Solution 
{
    public boolean isAnagram(String s, String t)
    {
        if(s.length() != t.length()){
        return false;}

        //convert strings into character arrays
        char[] sSort = s.toCharArray();
        char[] tSort = t.toCharArray();

        Arrays.sort(sSort);
        Arrays.sort(tSort);

        return Arrays.equals(sSort, tSort);
    }
}