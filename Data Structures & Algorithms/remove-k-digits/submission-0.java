class Solution {
    public String removeKdigits(String num, int k) {
         StringBuilder stack = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            char current = num.charAt(i);

            // Remove larger previous digits
            while (stack.length() > 0 &&
                   k > 0 &&
                   stack.charAt(stack.length() - 1) > current) {

                stack.deleteCharAt(stack.length() - 1);
                k--;
            }

            stack.append(current);
        }

        // If k digits are still remaining, remove from the end
        while (k > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }

        // Remove leading zeros
        int index = 0;

        while (index < stack.length() && stack.charAt(index) == '0') {
            index++;
        }

        String result = stack.substring(index);

        return result.length() == 0 ? "0" : result;
    }
}
