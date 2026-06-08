package com.leanquiz.modules.economy.payment.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VNPayPaymentRequest {
    private String amount;
    private String vnp_Command;
    private String vnp_BankCode; // Optional
    private String vnp_CurrCode;
    private String orderInfo;
    private String orderType;
    private String vnp_TxnRef;
    private String language;
}
