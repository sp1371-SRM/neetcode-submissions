class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        char[] sarr = s.toCharArray();

        int front = 0;
        int back = sarr.length - 1;

        while (front < back) {
            if (sarr[front] != sarr[back])
                return false;

            front++;
            back--;
        }

        return true;
    }
}