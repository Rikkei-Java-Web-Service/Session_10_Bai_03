package com.rikkei.bai3.service;

import com.rikkei.bai3.dto.InventoryRequest;
import com.rikkei.bai3.entity.Product;
import com.rikkei.bai3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private final ProductRepository productRepository;

    public void importProduct(InventoryRequest request) {
        Product p = productRepository.findBySku(request.getSku()).orElse(null);
        if (p == null) {
            log.warn("Lỗi nghiệp vụ: Không tìm thấy mã SKU: {}", request.getSku());
            return;
        }
        p.setQuantity(p.getQuantity() + request.getQuantity());
        productRepository.save(p);
        log.info("Nhập kho thành công SKU: {}, số lượng: {}", request.getSku(), request.getQuantity());
    }

    public void exportProduct(InventoryRequest request) {
        Product p = productRepository.findBySku(request.getSku()).orElse(null);
        if (p == null) {
            log.warn("Lỗi nghiệp vụ: Không tìm thấy mã SKU: {}", request.getSku());
            return;
        }
        if (request.getQuantity() > p.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
        
        int updated = productRepository.decreaseQuantity(request.getSku(), request.getQuantity());
        if (updated > 0) {
            log.info("Xuất kho thành công SKU: {}, số lượng: {}", request.getSku(), request.getQuantity());
        }
    }

    public List<Product> getLowStock() {
        log.info("Lấy danh sách hàng sắp hết (quantity < 5)");
        return productRepository.findByQuantityLessThan(5L);
    }
}
