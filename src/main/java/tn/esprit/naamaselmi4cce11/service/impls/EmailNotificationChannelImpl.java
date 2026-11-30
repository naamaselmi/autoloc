package tn.esprit.naamaselmi4cce11.service.impls;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tn.esprit.naamaselmi4cce11.service.INotificationChannel;
import tn.esprit.naamaselmi4cce11.service.location.legacy.SmtpClient;

@Component
public class EmailNotificationChannelImpl implements INotificationChannel {

    private final SmtpClient smtpClient;

    public EmailNotificationChannelImpl(
            @Value("${autoloc.notification.smtp.host:smtp.autoloc.tn}") String host,
            @Value("${autoloc.notification.smtp.port:25}") int port) {
        this.smtpClient = new SmtpClient(host, port);
    }

    @Override
    public boolean supporte(String canal) {
        return "EMAIL".equalsIgnoreCase(canal);
    }

    @Override
    public void envoyer(String destinataire, String message) {
        smtpClient.send(destinataire, message);
    }
}
