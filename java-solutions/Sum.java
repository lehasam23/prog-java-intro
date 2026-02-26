public class Sum {
    public static void main(String[] args) {
        int sum = 0;
        for (String arg : args) {
            int l;
            for (int r = 0; r < arg.length(); r++) {
                l = 0;
                while (r < arg.length() && !Character.isWhitespace(arg.charAt(r))) {
                    if (l == 0) {
                        l = r + 1;
                    }
                    r++;
                }
                if (l != 0) {
                    sum += Integer.parseInt(arg.substring(l - 1, r));
                }
            }
        }
        System.out.println(sum);
    }
}