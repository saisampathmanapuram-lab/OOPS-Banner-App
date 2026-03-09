public class OOPSBannerUC3 {

    public static void main(String[] args) {
        // Each letter represented as 7 lines of strings, width 9
        String[] O = {
            String.join("", "*****", "   ", "*****"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*****", "   ", "*****")
        };

        String[] P = {
            String.join("", "*****", " ", "*****"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*   *", " ", "*   *"),
            String.join("", "*****", " ", "*****"),
            String.join("", "*", " ", "    "),
            String.join("", "*", " ", "    "),
            String.join("", "*", " ", "    ")
        };

        String[] S = {
            String.join("", " *****", " ", " "),
            String.join("", "*     ", " ", " "),
            String.join("", "*     ", " ", " "),
            String.join("", " *****", " ", " "),
            String.join("", "     *", " ", " "),
            String.join("", "     *", " ", " "),
            String.join("", " *****", " ", " ")
        };

        // Print the banner line by line
        for (int i = 0; i < 7; i++) {
            String line = String.join("  ", O[i], O[i], P[i], S[i]);
            System.out.println(line);
        }
    }
}