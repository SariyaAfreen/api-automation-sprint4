package utils;

public class TokenManager {

    private static String token;

    public static void generateToken() {
        // Your token generation logic
        System.out.println("Token generated (dummy for now).");
        token = "dummyToken";
    }

    public static String getToken() {
        if (token == null || token.isEmpty()) {
            generateToken();
        }
        return token;
    }
}
