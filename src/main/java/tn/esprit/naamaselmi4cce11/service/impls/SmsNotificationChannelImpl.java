package tn.esprit.naamaselmi4cce11.service.impls;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tn.esprit.naamaselmi4cce11.service.INotificationChannel;
import tn.esprit.naamaselmi4cce11.service.location.legacy.SmsGateway;

@Component
public class SmsNotificationChannelImpl implements INotificationChannel {

    private final SmsGateway primaryGateway;
    private final SmsGateway backupGateway;

    @Autowired
    public SmsNotificationChannelImpl(
            @Value("${autoloc.notification.sms.primary-url:https://sms.autoloc.tn}") String primaryUrl,
            @Value("${autoloc.notification.sms.backup-url:https://sms-backup.autoloc.tn}") String backupUrl) {
        this(new SmsGateway(primaryUrl), new SmsGateway(backupUrl));
    }

    public SmsNotificationChannelImpl(SmsGateway primaryGateway, SmsGateway backupGateway) {
        this.primaryGateway = primaryGateway;
        this.backupGateway = backupGateway;
    }

    @Override
    public boolean supporte(String canal) {
        return "SMS".equalsIgnoreCase(canal);
    }

    @Override
    public void envoyer(String destinataire, String message) {
        try {
            primaryGateway.send(destinataire, message);
        } catch (RuntimeException primaryFailure) {
            try {
                backupGateway.send(destinataire, message);
            } catch (RuntimeException backupFailure) {
                backupFailure.addSuppressed(primaryFailure);
                throw backupFailure;
            }
        }
    }
}
