public class SumFloatPunct {
    public static void main(String[] args) {
        float sum = 0;
        for (String arg : args) {
            int l;
            for (int r = 0; r < arg.length(); r++) {
                l = 0;
                while (r < arg.length() &&
                        !Character.isWhitespace(arg.charAt(r)) &&
                        Character.getType(arg.charAt(r)) != Character.START_PUNCTUATION &&
                        Character.getType(arg.charAt(r)) != Character.END_PUNCTUATION) {
                    if (l == 0) {
                        l = r + 1;
                    }
                    r++;
                }
                if (l != 0) {
                    sum += Float.parseFloat(arg.substring(l - 1, r));
                }
            }
        }
        System.out.println(sum);
    }
}
