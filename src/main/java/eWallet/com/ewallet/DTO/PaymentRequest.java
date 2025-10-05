package eWallet.com.ewallet.DTO;

import java.math.BigDecimal;

public record PaymentRequest(String walletUserId , BigDecimal amount, String Currency , String provider, String description) {
}
