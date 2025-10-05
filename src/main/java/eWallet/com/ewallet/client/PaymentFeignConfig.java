package eWallet.com.ewallet.client;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;

public class PaymentFeignConfig implements RequestInterceptor {

    @Value("${payment.gateway.apikey}")
    private String apiKey;
    @Override
    public void apply(RequestTemplate template) {
        template.header("X-API-KEY", apiKey == null ? "" : apiKey);
    }
}
