package tn.esprit.naamaselmi4cce11.exception;

import java.time.LocalDateTime;

public record ApiErrorResponse(int statut, String message, LocalDateTime horodatage) {
}
