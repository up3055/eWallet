package eWallet.com.ewallet.client;

import eWallet.com.ewallet.DTO.PaymentRequest;
import eWallet.com.ewallet.DTO.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface PaymentGatewayClient {



    @FeignClient(name = "payment-gateway", url = "${payment.gateway.url}", configuration = PaymentFeignConfig.class)
    public interface PaymentGatewayClient {
        @PostMapping("/payments/initiate")
        PaymentResponse initiatePayment(@RequestBody PaymentRequest request);
    }
}
