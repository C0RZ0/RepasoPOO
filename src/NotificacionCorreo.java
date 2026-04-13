public class NotificacionCorreo extends Notificacion{

    protected NotificacionCorreo(String receptorNotificacion){
        super(receptorNotificacion);
    }

    @Override
    protected String getTipoCanal(){
        return "correo";
    }
}
