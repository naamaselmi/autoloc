package tn.esprit.naamaselmi4cce11.service.impls;

import tn.esprit.naamaselmi4cce11.service.INotificationChannel;

public class MockNotificationChannel implements INotificationChannel {

    private String dernierDestinataire;
    private String dernierMessage;

    @Override
    public boolean supporte(String canal) {
        return true;
    }

    @Override
    public void envoyer(String destinataire, String message) {
        dernierDestinataire = destinataire;
        dernierMessage = message;
    }

    public String getDernierDestinataire() {
        return dernierDestinataire;
    }

    public String getDernierMessage() {
        return dernierMessage;
    }
}
