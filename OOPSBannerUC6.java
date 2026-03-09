public class OOPSBannerUC6 {
    
    
    // Helper methods to generate letter patterns
    public static String[] getO() {
        return new String[] {
            "*****",
            "*   *",
            "*   *",
            "*   *",
            "*   *",
            "*   *",
            "*****"
        };
    }

    public static String[] getP() {
        return new String[] {
            "*****",
            "*   *",
            "*   *",
            "*****",
            "*",
            "*",
            "*"
        };
    }

    public static String[] getS() {
        return new String[] {
            "*****",
            "*",
            "*",
            "*****",
            "    *",
            "    *",
            "*****"
        };
    }

    public static void main(String[] args) {
        // Construct the banner line by line
        String[] O = getO();
        String[] P = getP();
        String[] S = getS();

        for (int i = 0; i < 7; i++) {
            // Print "OOPS" using the helper methods
            System.out.println(O[i] + " " + O[i] + " " + P[i] + " " + S[i]);
        }
    }
}