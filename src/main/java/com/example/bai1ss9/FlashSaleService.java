package com.example.bai1ss9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Dang xu ly ma: {} cho user: {}", code, userId);

        try {
            // ... logic
            logger.info("Ap dung ma giam gia thanh cong. code={}, userId={}", code, userId);
        } catch (Exception e) {
            logger.error("Ap dung ma giam gia that bai. code={}, userId={}", code, userId, e);
        }
    }
}
