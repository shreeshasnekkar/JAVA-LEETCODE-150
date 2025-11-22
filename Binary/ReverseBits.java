class Solution {
    public int reverseBits(int n) {
        String binary = Integer.toBinaryString(n);
        String rev = "";
        for(int i=binary.length()-1; i>=0; i--)
            rev = rev + binary.substring(i,i+1);
        for(int j=0; j<32-binary.length(); j++)
            rev = rev + "0";
        return Integer.parseInt(rev,2);
    }
}
