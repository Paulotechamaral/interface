public class UsuarioService {
    private Notification notification;

    public UsuarioService(Notification notification){
        this.notification = notification;
    }

    public void registration(String nome){
        System.out.println("Usuario " + nome + "registrado");
        notification.enviarMensagem("Bem-VIndo " + nome + "!!");
    }
}
