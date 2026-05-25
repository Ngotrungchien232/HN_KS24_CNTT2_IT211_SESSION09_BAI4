package com.session09_bai4.service;



import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryService {

    public void updateStock(String productId, int qty) {
        log.debug("DEBUG: Bat dau xu ly cap nhat kho."
                + " ProductId: {} | So luong: {}", productId, qty);

        log.info("Cap nhat kho. ProductId: {} | So luong: {}",
                productId, qty);

        if (qty <= 0) {
            log.warn("So luong khong hop le."
                    + " ProductId: {} | So luong: {}", productId, qty);
            return;
        }

        log.info("Cap nhat kho thanh cong."
                + " ProductId: {} | So luong moi: {}", productId, qty);
    }
}