public class App {
    public static void main(String[] args) {
        System.out.println("=== Demostración del Patrón Builder ===");

        // Construcción de un usuario administrador con perfil completo paso a paso
        UserAccount adminUser = new UserAccount.UserAccountBuilder("admin_dev", "admin@empresa.com")
                .withPhoneNumber("+525512345678")
                .enableTwoFactor(true)
                .withThemePreference("Dark")
                .build();

        // Construcción de un usuario básico omitiendo parámetros opcionales de forma limpia
        UserAccount basicUser = new UserAccount.UserAccountBuilder("juan_perez", "juan@correo.com")
                .build();

        // Impresión en consola para verificar los objetos creados
        System.out.println("Usuario Admin: " + adminUser);
        System.out.println("Usuario Básico: " + basicUser);
    }
}