
class Solution {
    public String solveEquation(String equation) {
        int xCount = 0;
        int constant = 0;

        String[] sides = equation.split("=");

        for (int side = 0; side < 2; side++) {
            String s = sides[side];
            int sign = 1;

            if (side == 1) {
                sign = -1;
            }

            int i = 0;

            while (i < s.length()) {
                int currentSign = 1;

                if (s.charAt(i) == '+') {
                    i++;
                } else if (s.charAt(i) == '-') {
                    currentSign = -1;
                    i++;
                }

                int num = 0;
                boolean hasNumber = false;

                while (i < s.length() &&
                       Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                    hasNumber = true;
                }

                if (i < s.length() && s.charAt(i) == 'x') {
                    xCount += sign * currentSign *
                              (hasNumber ? num : 1);
                    i++;
                } else {
                    constant += sign * currentSign * num;
                }
            }
        }

        if (xCount == 0) {
            if (constant == 0) {
                return "Infinite solutions";
            }
            return "No solution";
        }

        return "x=" + (-constant / xCount);
    }
}
