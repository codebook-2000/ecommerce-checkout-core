package com.ecommerce.checkoutcore.controller;

import com.ecommerce.checkoutcore.dto.CheckoutSummary;
import com.ecommerce.checkoutcore.service.CheckoutService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @GetMapping("/total")
    public ResponseEntity<CheckoutSummary> getCartTotal(
            HttpServletRequest request,
            @RequestParam(required = false) String couponCode) {

        // Extracting userId directly from the JWT context enforces isolation
        Long userId = (Long) request.getAttribute("userId");

        CheckoutSummary summary = checkoutService.calculateTotal(userId, couponCode);
        return ResponseEntity.ok(summary);
    }
}