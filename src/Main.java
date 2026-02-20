public class Main {

    public static void main(String[] args) {

        UsuarioService usuarioEmail =
                new UsuarioService(new EmailNotification());

        usuarioEmail.registration("Jonas");

        System.out.println();

        UsuarioService usuarioWhatsapp =
                new UsuarioService(new WhatsappNotification());

        usuarioWhatsapp.registration("Marcela");
        System.out.println();

        UsuarioService usuarioSms =
                new UsuarioService(new SmsNotification());
        usuarioSms.registration(("Ronaldo"));
    }
}