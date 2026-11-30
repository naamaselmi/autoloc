package tn.esprit.naamaselmi4cce11.service;

public interface INotificationChannel {

    boolean supporte(String canal);

    void envoyer(String destinataire, String message);
}
