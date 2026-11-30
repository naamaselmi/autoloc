package tn.esprit.naamaselmi4cce11.service.impls;

import org.springframework.stereotype.Component;

import tn.esprit.naamaselmi4cce11.service.INotificationChannel;

@Component
public class WhatsAppNotificationChannelImpl implements INotificationChannel {

    @Override
    public boolean supporte(String canal) {
        return "WHATSAPP".equalsIgnoreCase(canal);
    }

    @Override
    public void envoyer(String destinataire, String message) {
        System.out.println("[WhatsApp simulé] -> " + destinataire + " : " + message);
    }
}
