package org.example.bt2.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bt2.dto.PaymentRequest;
import org.example.bt2.entity.OrderEntity;
import org.example.bt2.entity.User;
import org.example.bt2.entity.UserAccount;
import org.example.bt2.repository.OrderRepository;
import org.example.bt2.repository.UserAccountRepository;
import org.example.bt2.repository.UserRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public OrderEntity pay(PaymentRequest request) {
        try {
            log.info("Bắt đầu thanh toán: orderId={}, userId={}, amount={}",
                    request.getOrderId(), request.getUserId(), request.getAmount());

            if (request.getAmount() != null && request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy user khi thanh toán: userId={}",
                                request.getUserId());
                        return new IllegalArgumentException("Không tìm thấy người dùng");
                    });

            OrderEntity order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy order khi thanh toán: orderId={}",
                                request.getOrderId());
                        return new IllegalArgumentException("Không tìm thấy đơn hàng");
                    });

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn("Order không thuộc về user thanh toán: orderId={}, ownerId={}, payerId={}",
                        order.getId(), order.getUser().getId(), user.getId());
                throw new IllegalArgumentException("Đơn hàng không thuộc về người dùng này");
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Order đã PAID, không cho thanh toán lại: orderId={}",
                        order.getId());
                throw new IllegalArgumentException("Đơn hàng đã được thanh toán");
            }

            UserAccount account = userAccountRepository.findByUser(user)
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy account của user: userId={}", user.getId());
                        return new IllegalArgumentException("Không tìm thấy tài khoản thanh toán");
                    });

            if (account.getBalance() < request.getAmount()) {
                log.warn("Số dư không đủ: userId={}, balance={}, amount={}",
                        user.getId(), account.getBalance(), request.getAmount());
                throw new IllegalArgumentException("Số dư không đủ");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");

            userAccountRepository.save(account);
            OrderEntity paidOrder = orderRepository.save(order);

            log.info("Thanh toán thành công: orderId={}, userId={}, paidAmount={}, remainingBalance={}, status={}",
                    paidOrder.getId(), user.getId(), request.getAmount(), account.getBalance(), paidOrder.getStatus());

            return paidOrder;

        } catch (DataAccessException e) {
            log.error("Lỗi database khi thanh toán: orderId={}, userId={}",
                    request.getOrderId(), request.getUserId(), e);
            throw e;

        } catch (IllegalArgumentException e) {
            log.warn("Thanh toán thất bại do lỗi nghiệp vụ: orderId={}, userId={}, reason={}",
                    request.getOrderId(), request.getUserId(), e.getMessage());
            throw e;

        } catch (RuntimeException e) {
            log.error("Lỗi hệ thống khi thanh toán: orderId={}, userId={}",
                    request.getOrderId(), request.getUserId(), e);
            throw e;
        }
    }
}
