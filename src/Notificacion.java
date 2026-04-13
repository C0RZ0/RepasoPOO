public abstract class Notificacion {
    protected final String receptorNotificacion;

    public Notificacion(String receptorNotificacion){
        if(receptorNotificacion == null || receptorNotificacion.isBlank()){
            throw new IllegalArgumentException("El receptor es invalido");
        }
        this.receptorNotificacion = receptorNotificacion;
    }

    protected abstract String getTipoCanal();

    public void enviarMensaje(String mensaje){
        System.out.println("Se envio el mensaje \"" + mensaje + "\"por " + getTipoCanal() + " a: " + receptorNotificacion);
    }
}
