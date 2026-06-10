package com.leanquiz.modules.economy.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

@Getter
@Component
public class VNPayConfig {

    @Value("${vnpay.PAY_URL}")
    private String VNP_PAY_URL;

    @Value("${vnpay.TMN_CODE}")
    private String VNP_TMN_CODE;

    @Value("${vnpay.VERSION}")
    private String VNP_VERSION;

    @Value("${vnpay.COMMAND}")
    private String VNP_COMMAND;

    @Value("${vnpay.HASH_SECRET}")
    private String VNP_HASH_SECRET;

    @Value("${vnpay.CURRCODE}")
    private String VNP_CURRCODE;

    @Value("${vnpay.LOCALE_VN}")
    private String VNP_LOCALE_VN;

    @Value("${vnpay.LOCALE_EN}")
    private String VNP_LOCALE_EN;

    private String VNP_RETURN_URL = "https://www.google.com";

    private int VNP_EXPIRE_TIME = 15; // In minutes

    public static String hmacSHA512(String secretKey, String signData) {
        try {
            // 1. Initialize the built-in Java Mac engine with HMAC-SHA512
            Mac hmacSHA512 = Mac.getInstance("HmacSHA512");
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
            hmacSHA512.init(secretKeySpec);

            // 2. Compute the hash and convert it to Hex instantly using native HexFormat
            byte[] rawBytes = hmacSHA512.doFinal(signData.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(rawBytes); // 🎯 Outputs perfect lowercase Hex for VNPay

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate VNPay secure hash", e);
        }
    }
}
