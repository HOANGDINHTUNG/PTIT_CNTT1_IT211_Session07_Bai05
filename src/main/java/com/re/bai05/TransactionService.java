package com.re.bai05;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    // Không còn bất kỳ lệnh if-else hay try-catch nào ở đây
    public String performTransaction(String walletAddress, double amount) {

        // ... Logic tương tác với Database hoặc Blockchain Network diễn ra ở đây ...

        return "Giao dịch thành công: Đã chuyển " + amount + " USD tới ví " + walletAddress;
    }
}