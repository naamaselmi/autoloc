package tn.esprit.naamaselmi4cce11.service.impls;

import java.util.List;

import org.springframework.stereotype.Service;

import tn.esprit.naamaselmi4cce11.service.INotificationChannel;
import tn.esprit.naamaselmi4cce11.service.INotificationService;

@Service
public class NotificationServiceImpl implements INotificationService {

    private final List<INotificationChannel> channels;

    public NotificationServiceImpl(List<INotificationChannel> channels) {
        this.channels = List.copyOf(channels);
    }

    @Override
    public void notifier(String canal, String destinataire, String message) {
        INotificationChannel channel = channels.stream()
                .filter(candidate -> candidate.supporte(canal))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Canal de notification inconnu : " + canal));
        channel.envoyer(destinataire, message);
    }
}
