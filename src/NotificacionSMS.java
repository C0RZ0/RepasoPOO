public class NotificacionSMS extends Notificacion{

    protected NotificacionSMS(String receptorNotificacion){
        super(receptorNotificacion);
    }

    @Override
    protected String getTipoCanal(){
        return "SMS";
    }
}
