class Solution {
    public int minimumLength(String s) {
        int size=s.length();
        int[] freq=new int[26];
     for(char ch:s.toCharArray())
     {
        freq[ch-'a']++;
     }
     for(int i=0;i<26;i++)
     {
        if(freq[i]%2!=0 && freq[i]!=0)size=size-freq[i]+1;
        else if(freq[i]==0)continue;
        else size=size-freq[i]+2;
     }
     return size;
    }
}