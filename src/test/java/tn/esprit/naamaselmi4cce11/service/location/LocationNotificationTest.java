package tn.esprit.naamaselmi4cce11.service.location;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import tn.esprit.naamaselmi4cce11.service.impls.MockNotificationChannel;
import tn.esprit.naamaselmi4cce11.service.impls.NotificationServiceImpl;
import tn.esprit.naamaselmi4cce11.service.impls.SmsNotificationChannelImpl;
import tn.esprit.naamaselmi4cce11.service.location.legacy.SmsGateway;

class LocationNotificationTest {

    @Test
    void smsUsesBackupWhenPrimaryFails() {
        String[] sentMessage = new String[1];
        SmsGateway primary = new SmsGateway("primary") {
            @Override
            public void send(String telephone, String message) {
                throw new IllegalStateException("Primary provider unavailable");
            }
        };
        SmsGateway backup = new SmsGateway("backup") {
            @Override
            public void send(String telephone, String message) {
                sentMessage[0] = telephone + ":" + message;
            }
        };

        new SmsNotificationChannelImpl(primary, backup).envoyer("22000000", "Contrat confirmé");

        assertEquals("22000000:Contrat confirmé", sentMessage[0]);
    }

    @Test
    void reportsFailureWhenBothSmsProvidersFail() {
        IllegalStateException primaryFailure = new IllegalStateException("Primary unavailable");
        IllegalArgumentException backupFailure = new IllegalArgumentException("Backup unavailable");
        SmsGateway primary = new SmsGateway("primary") {
            @Override
            public void send(String telephone, String message) {
                throw primaryFailure;
            }
        };
        SmsGateway backup = new SmsGateway("backup") {
            @Override
            public void send(String telephone, String message) {
                throw backupFailure;
            }
        };

        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> new SmsNotificationChannelImpl(primary, backup)
                        .envoyer("22000000", "Contrat confirmé"));

        assertEquals(1, thrown.getSuppressed().length);
        assertEquals(primaryFailure, thrown.getSuppressed()[0]);
    }

    @Test
    void mockChannelCapturesNotificationWithoutSendingIt() {
        MockNotificationChannel mockChannel = new MockNotificationChannel();
        NotificationServiceImpl notificationService =
                new NotificationServiceImpl(List.of(mockChannel));

        notificationService.notifier("SMS", "22000000", "Contrat confirmé");

        assertEquals("22000000", mockChannel.getDernierDestinataire());
        assertEquals("Contrat confirmé", mockChannel.getDernierMessage());
    }
}
