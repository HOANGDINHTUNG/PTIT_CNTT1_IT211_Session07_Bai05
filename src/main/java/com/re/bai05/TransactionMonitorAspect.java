package com.re.bai05;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {

    private static final Logger logger = LoggerFactory.getLogger(TransactionMonitorAspect.class);

    // Chặn hàm performTransaction và lấy trực tiếp 2 tham số walletAddress, amount
    @Before(value = "execution(* com.startup.crypto.service.TransactionService.performTransaction(..)) && args(walletAddress, amount)", argNames = "walletAddress,amount")
    public void inspectTransaction(String walletAddress, double amount) {

        logger.info("[MONITOR] Bắt đầu kiểm duyệt giao dịch chuyển {} USD đến ví: {}", amount, walletAddress);

        // 1. Bẫy dữ liệu: Số tiền âm
        if (amount <= 0) {
            logger.error("[REJECTED] Số tiền giao dịch không hợp lệ: {}", amount);
            throw new InvalidAmountException("Số lượng tiền gửi phải lớn hơn 0.");
        }

        // 2. Bẫy dữ liệu: Địa chỉ ví quá ngắn
        if (walletAddress == null || walletAddress.trim().length() < 5) {
            logger.error("[REJECTED] Địa chỉ ví rỗng hoặc sai định dạng: {}", walletAddress);
            throw new InvalidAddressException("Địa chỉ ví nhận tài sản phải có độ dài từ 5 ký tự trở lên.");
        }

        // 3. Quy tắc nghiệp vụ: Giám sát giao dịch giá trị cao
        if (amount > 10000) {
            logger.warn("[ALERT] Phát hiện giao dịch rủi ro cao (Vượt 10,000 USD). Cần duyệt thủ công.");
            throw new HighRiskException("Giao dịch vượt hạn mức 10,000 USD. Vui lòng chờ quản trị viên phê duyệt.");
        }

        logger.info("[PASSED] Giao dịch hợp lệ. Chuyển quyền điều khiển cho Service.");
    }
}