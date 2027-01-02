import java.util.*;

class Solution {
    public int secondHighest(String s) {
        List<Integer> digits = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                digits.add(c - '0');
            }
        }

        int largest = -1;
        int second = -1;

        for (int d : digits) {
            if (d > largest) {
                second = largest;
                largest = d;
            } 
            else if (d < largest && d > second) {
                second = d;
            }
        }

        return second;
    }
}