public class UserAccount {
    // Parámetros obligatorios
    private final String username;
    private final String email;
    
    // Parámetros opcionales
    private final String phoneNumber;
    private final boolean isTwoFactorEnabled;
    private final String themePreference;

    private UserAccount(UserAccountBuilder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.isTwoFactorEnabled = builder.isTwoFactorEnabled;
        this.themePreference = builder.themePreference;
    }

    // Getters
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public boolean isTwoFactorEnabled() { return isTwoFactorEnabled; }
    public String getThemePreference() { return themePreference; }

    @Override
    public String toString() {
        return "UserAccount{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", isTwoFactorEnabled=" + isTwoFactorEnabled +
                ", themePreference='" + themePreference + '\'' +
                '}';
    }

    // Clase Builder Interna Estática
    public static class UserAccountBuilder {
        private final String username;
        private final String email;
        private String phoneNumber = "N/A";
        private boolean isTwoFactorEnabled = false;
        private String themePreference = "Light";

        public UserAccountBuilder(String username, String email) {
            this.username = username;
            this.email = email;
        }

        public UserAccountBuilder withPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public UserAccountBuilder enableTwoFactor(boolean isEnabled) {
            this.isTwoFactorEnabled = isEnabled;
            return this;
        }

        public UserAccountBuilder withThemePreference(String theme) {
            this.themePreference = theme;
            return this;
        }

        public UserAccount build() {
            return new UserAccount(this);
        }
    }
}