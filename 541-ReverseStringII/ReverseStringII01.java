class Solution {
    public String reverseStr(String s, int k) {
        
        char[] arr = s.toCharArray();
        int length=s.length();
        for ( int i = 0; i<length;i++){
            if( length < k || length < 2 * k && length >= k){
                for ( int j = 0; j < k / 2; j++){
                int temp = arr[j];
                arr[j]=arr[k-i-j];
                arr[k-i-j]=(char)temp;
                }
                break;
            }
            else if ( length >= 2 * k){
                int temp = arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=(char)temp;
                i+=3;

            } 
        }
        return new String(arr);
        
    }
}