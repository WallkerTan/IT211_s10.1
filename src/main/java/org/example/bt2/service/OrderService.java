package org.example.bt2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bt2.dto.CreateOrderRequest;
import org.example.bt2.entity.OrderEntity;
import org.example.bt2.entity.User;
import org.example.bt2.repository.OrderRepository;
import org.example.bt2.repository.UserRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderEntity createOrder(CreateOrderRequest request) {
        try {
            log.info("Bắt đầu tạo order: userId={}, totalAmount={}",
                    request.getUserId(), request.getTotalAmount());

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy user khi tạo order: userId={}",
                                request.getUserId());
                        return new IllegalArgumentException("Không tìm thấy người dùng");
                    });

            OrderEntity order = OrderEntity.builder()
                    .user(user)
                    .totalAmount(request.getTotalAmount())
                    .status("PENDING")
                    .build();

            OrderEntity savedOrder = orderRepository.save(order);

            log.info("Tạo order thành công: orderId={}, userId={}, status={}",
                    savedOrder.getId(), user.getId(), savedOrder.getStatus());

            return savedOrder;

        } catch (DataAccessException e) {
            log.error("Lỗi database khi tạo order: userId={}", request.getUserId(), e);
            throw e;
        }
    }
}
