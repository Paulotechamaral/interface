public class WhatsappNotification implements Notification{

    @Override
    public void enviarMensagem(String mensagem){
        System.out.println("Enviando mensagem pelo Whatsapp: " + mensagem);
    }
}
