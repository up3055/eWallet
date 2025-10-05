package eWallet.com.ewallet.DTO;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponse(UUID transactionId, String status, String provider, BigDecimal amount, String currency, String providerRedirectUrl) {
}
