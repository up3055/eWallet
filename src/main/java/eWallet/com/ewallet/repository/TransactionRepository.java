package eWallet.com.ewallet.repository;

import eWallet.com.ewallet.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository extends JpaRepository<Transaction , Long> {
    @Query("select t from Transaction t where t.wallet.user.id = :userId"
            + " and (:type is null or t.type = :type)"
            + " and (:from is null or t.timestamp >= :from)"
            + " and (:to is null or t.timestamp <= :to)")
    Page<Transaction> findByUserIdAndFilters(@Param("userId") Long userId,
                                             @Param("type") String type,
                                             @Param("from") java.time.LocalDateTime from,
                                             @Param("to") java.time.LocalDateTime to,
                                             Pageable pageable);
}

