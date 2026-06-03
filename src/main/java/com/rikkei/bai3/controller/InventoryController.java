package com.rikkei.bai3.controller;

import com.rikkei.bai3.dto.InventoryRequest;
import com.rikkei.bai3.dto.KeeperRequest;
import com.rikkei.bai3.dto.ProductRequest;
import com.rikkei.bai3.entity.Product;
import com.rikkei.bai3.entity.WarehouseKeeper;
import com.rikkei.bai3.repository.ProductRepository;
import com.rikkei.bai3.repository.WarehouseKeeperRepository;
import com.rikkei.bai3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {
    
    private final InventoryService inventoryService;
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody ProductRequest req) {
        Product p = new Product();
        p.setName(req.getName());
        p.setQuantity(req.getQuantity());
        p.setSku(req.getSku());
        return ResponseEntity.ok(productRepository.save(p));
    }

    @PostMapping("/keepers")
    public ResponseEntity<?> createKeeper(@RequestBody KeeperRequest req) {
        WarehouseKeeper k = new WarehouseKeeper();
        k.setFullName(req.getName());
        k.setStaffCode(req.getStaffCode());
        return ResponseEntity.ok(keeperRepository.save(k));
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<?> importInv(@RequestBody InventoryRequest req) {
        inventoryService.importProduct(req);
        return ResponseEntity.ok("Nhập kho hoàn tất");
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<?> exportInv(@RequestBody InventoryRequest req) {
        inventoryService.exportProduct(req);
        return ResponseEntity.ok("Xuất kho hoàn tất");
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<?> lowStock() {
        return ResponseEntity.ok(inventoryService.getLowStock());
    }
}
