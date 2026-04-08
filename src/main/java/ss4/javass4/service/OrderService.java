package ss4.javass4.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }
}