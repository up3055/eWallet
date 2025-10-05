package eWallet.com.ewallet.service;

import eWallet.com.ewallet.DTO.PaymentRequest;
import eWallet.com.ewallet.DTO.PaymentResponse;
import eWallet.com.ewallet.DTO.WalletResponse;
import eWallet.com.ewallet.client.PaymentGatewayClient;
import eWallet.com.ewallet.entity.Transaction;
import eWallet.com.ewallet.entity.User;
import eWallet.com.ewallet.entity.Wallet;
import eWallet.com.ewallet.repository.TransactionRepository;
import eWallet.com.ewallet.repository.UserRepository;
import eWallet.com.ewallet.repository.WalletRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

public class WalletService {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final PaymentGatewayClient paymentGatewayClient;

    public WalletService(UserRepository userRepository ,WalletRepository walletRepository ,TransactionRepository transactionRepository,PaymentGatewayClient paymentGatewayClient){
        this.userRepository =userRepository;
        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
        this.paymentGatewayClient = paymentGatewayClient;
    }

    @Transactional
    public WalletResponse addMoney(Long userId , Double amount){
          User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not Found"));
          Wallet wallet  = Optional.ofNullable(user.getWallet()).orElseGet(()->{
           Wallet w = Wallet.builder().balance(0.0).user(user).build();
          user.setWallet(w);
          return w;
          });

        PaymentResponse response =  paymentGatewayClient.initiatePayment(new PaymentRequest(userId.toString(), java.math.BigDecimal.valueOf(amount),"INR", "UPI", "Top-up"));
         if(!"SUCCESS".equalsIgnoreCase(response.status())){
             throw  new RuntimeException("Payment failed" + response);
         }

         wallet.setBalance(wallet.getBalance() + amount);
         walletRepository.save(wallet);

         Transaction txn = Transaction.builder()
                 .amount(amount)
                 .type("Credit")
                 .timestamp(LocalDateTime.now())
                 .wallet(wallet).build();
         transactionRepository.save(txn);

         return new WalletResponse(wallet.getBalance(),"Money added successfully");
    }


}

