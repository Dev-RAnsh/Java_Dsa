class Solution {
    boolean isVowel(char str, char[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (str == arr[i]) {
                return true;
            }
        }
        return false;
    }

    public String reverseVowels(String s) {
        char[] str = s.toCharArray();
        char[] arr = { 'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' };
        int left = 0, right = str.length - 1;
        while (left < right) {

            if (!isVowel(str[right], arr)){
                right--;
            }else if (!isVowel(str[left], arr)){
                left++;
            }else {
                char temp = str[left];
                str[left] = str[right];
                str[right] = temp;
                left++;
                right--;
            }
        }
        
        return new String(str);
    }
}