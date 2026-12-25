class Solution {
    public boolean isValid(String s) {
        char[] arr = s.toCharArray();
        char[] stack = new char[arr.length];
        int top = -1;

        for (char c : arr) {
            if (c == '(') {
                stack[++top] = c;
            }
            else if (c == '{') {
                stack[++top] = c;
            }
            else if (c == '[') {
                stack[++top] = c;
            }
            else if (top >= 0 && stack[top] == '(') {
                if (c == ')') {
                    top--;
                } else {
                    return false;
                }
            }
            else if (top >= 0 && stack[top] == '[') {
                if (c == ']') {
                    top--;
                } else {
                    return false;
                }
            }
            else if (top >= 0 && stack[top] == '{') {
                if (c == '}') {
                    top--;
                } else {
                    return false;
                }
            }
            else {
                return false;
            }
        }

        return top == -1;
    }
}