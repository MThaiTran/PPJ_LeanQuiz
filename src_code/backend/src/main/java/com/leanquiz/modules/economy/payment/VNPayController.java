package com.leanquiz.modules.economy.payment;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.payment.dtos.VNPayPaymentRequest;
import com.leanquiz.modules.economy.payment.dtos.VNPayPaymentResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;

@RequestMapping("/payment")
@RestController
@RequiredArgsConstructor
public class VNPayController {

    private final VNPayService vnPayService;

    @PostMapping("/get-payment-url")
    public ResponseEntity<ApiResponse<?>> getPaymentUrl(
            @RequestBody @Valid VNPayPaymentRequest request,
            HttpServletRequest httpServletRequest
            ) throws UnsupportedEncodingException {
        ApiResponse<VNPayPaymentResponse> response = new ApiResponse<>();
//        vnPayService.getConfigs();
        response.setData(vnPayService.getPaymentLink(request, httpServletRequest.getRemoteAddr()));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ipn")
    public ResponseEntity<ApiResponse<?>> handleIPN(HttpServletRequest request) {
        ApiResponse<String> response = new ApiResponse<>();
        // Here you would parse the request parameters and verify the IPN message
        // For demonstration, we will just return a success message
        response.setData("IPN received successfully!");
        return ResponseEntity.ok(response);
    }

}
