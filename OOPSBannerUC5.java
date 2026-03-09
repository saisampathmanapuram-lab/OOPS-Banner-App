public class OOPSBannerUC5 {
    public static void main(String[] args) {
        // Declare and initialize the banner lines in a single statement
        String[] bannerLines = {
            String.join("", "*****   *****  *****   *****  *****   *****  *****"),
            String.join("", "*   * *   *   *   * *   * *     *       *    *   *"),
            String.join("", "*   * *   *   *   * *   * *     *       *    *   *"),
            String.join("", "*   * *   *   *****   *****  *****       *    *****"),
            String.join("", "*   * *   *   *         *       *       *    *   *"),
            String.join("", "*   * *   *   *         *       *       *    *   *"),
            String.join("", "*****   *****  *         *    *****       *    *****")
        };

        // Use enhanced for-loop to print each line
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}