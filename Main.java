class Solution {
    public int myAtoi(String s) {
        int i = 0, n = s.length();
        // 1. Ignore leading whitespaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // 2. Handle sign
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // 3. Convert digits
        long result = 0; // use long to detect overflow
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            result = result * 10 + digit;

            // 4. Handle overflow
            if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;

            i++;
        }

        return (int) (sign * result);
    }
}
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        
        System.out.println(sol.myAtoi("42"));              // 42
        System.out.println(sol.myAtoi("   -42"));          // -42
        System.out.println(sol.myAtoi("4193 with words")); // 4193
        System.out.println(sol.myAtoi("words and 987"));   // 0
        System.out.println(sol.myAtoi("-91283472332"));    // -2147483648 (clamped)
    }
}
