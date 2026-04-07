package ar.unrn.concurso;

public class FakeMailNotificador implements Notificador{
    private String ultimoGmailReceptor;
    private int cantMailsResividos = 0;

    @Override
    public void notificar(String to) {
        ultimoGmailReceptor = to;
        cantMailsResividos++;
    }

    public String getUltimoGmailReceptor() {
        return ultimoGmailReceptor;
    }

    public int getCantMailsResividos() {
        return cantMailsResividos;
    }
}
