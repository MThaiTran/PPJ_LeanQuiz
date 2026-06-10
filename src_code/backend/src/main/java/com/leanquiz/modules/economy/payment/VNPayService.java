package com.leanquiz.modules.economy.payment;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.leanquiz.modules.economy.payment.dtos.VNPayPaymentRequest;
import com.leanquiz.modules.economy.payment.dtos.VNPayPaymentResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VNPayService {

    private final VNPayConfig vnPayConfig;

    public VNPayPaymentResponse getPaymentLink(VNPayPaymentRequest request, String ipAddress)
            throws UnsupportedEncodingException {
        String vnp_Version = vnPayConfig.getVNP_VERSION();
        String vnp_Command = vnPayConfig.getVNP_COMMAND();
        String vnp_OrderInfo = request.getOrderInfo();
        String orderType = request.getOrderType();
        String vnp_TxnRef = (int) (Math.random() * 1000) + "";
        String vnp_IpAddr = ipAddress;
        String vnp_TmnCode = vnPayConfig.getVNP_TMN_CODE();

        int amount = Integer.parseInt(request.getAmount()) * 100;

        Map<String, String> vnp_Params = new HashMap();
        vnp_Params.put("vnp_Version", vnp_Version);
        vnp_Params.put("vnp_Command", vnp_Command);
        vnp_Params.put("vnp_TmnCode", vnp_TmnCode);
        vnp_Params.put("vnp_Amount", String.valueOf(amount));
        vnp_Params.put("vnp_CurrCode", "VND");
        String bank_code = request.getVnp_BankCode();
        if (bank_code != null && !bank_code.isEmpty()) {
            vnp_Params.put("vnp_BankCode", bank_code);
        }
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);
        vnp_Params.put("vnp_OrderInfo", vnp_OrderInfo);
        vnp_Params.put("vnp_OrderType", orderType);

        String locate = request.getLanguage();
        if (locate != null && !locate.isEmpty()) {
            vnp_Params.put("vnp_Locale", locate);
        } else {
            vnp_Params.put("vnp_Locale", "vn");
        }

        vnp_Params.put("vnp_ReturnUrl", vnPayConfig.getVNP_RETURN_URL());
        vnp_Params.put("vnp_IpAddr", vnp_IpAddr);
        Calendar cld = Calendar.getInstance(TimeZone.getTimeZone("Etc/GMT+7"));

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String vnp_CreateDate = formatter.format(cld.getTime());

        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);
        cld.add(Calendar.MINUTE, vnPayConfig.getVNP_EXPIRE_TIME());
        String vnp_ExpireDate = formatter.format(cld.getTime());

        // Add Params of 2.1.0 Version
        vnp_Params.put("vnp_ExpireDate", vnp_ExpireDate);

        //        //Billing
        //        vnp_Params.put("vnp_Bill_Mobile", req.getParameter("txt_billing_mobile"));
        //        vnp_Params.put("vnp_Bill_Email", req.getParameter("txt_billing_email"));
        //        String fullName = (req.getParameter("txt_billing_fullname")).trim();
        //        if (fullName != null && !fullName.isEmpty()) {
        //            int idx = fullName.indexOf(' ');
        //            String firstName = fullName.substring(0, idx);
        //            String lastName = fullName.substring(fullName.lastIndexOf(' ') + 1);
        //            vnp_Params.put("vnp_Bill_FirstName", firstName);
        //            vnp_Params.put("vnp_Bill_LastName", lastName);
        //
        //        }
        //        vnp_Params.put("vnp_Bill_Address", req.getParameter("txt_inv_addr1"));
        //        vnp_Params.put("vnp_Bill_City", req.getParameter("txt_bill_city"));
        //        vnp_Params.put("vnp_Bill_Country", req.getParameter("txt_bill_country"));
        //        if (req.getParameter("txt_bill_state") != null && !req.getParameter("txt_bill_state").isEmpty()) {
        //            vnp_Params.put("vnp_Bill_State", req.getParameter("txt_bill_state"));
        //        }
        //
        //        // Invoice
        //        vnp_Params.put("vnp_Inv_Phone", req.getParameter("txt_inv_mobile"));
        //        vnp_Params.put("vnp_Inv_Email", req.getParameter("txt_inv_email"));
        //        vnp_Params.put("vnp_Inv_Customer", req.getParameter("txt_inv_customer"));
        //        vnp_Params.put("vnp_Inv_Address", req.getParameter("txt_inv_addr1"));
        //        vnp_Params.put("vnp_Inv_Company", req.getParameter("txt_inv_company"));
        //        vnp_Params.put("vnp_Inv_Taxcode", req.getParameter("txt_inv_taxcode"));
        //        vnp_Params.put("vnp_Inv_Type", req.getParameter("cbo_inv_type"));

        // Build data to hash and querystring
        List<String> fieldNames = new ArrayList(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        Iterator itr = fieldNames.iterator();
        while (itr.hasNext()) {
            String fieldName = (String) itr.next();
            String fieldValue = (String) vnp_Params.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                // Build hash data
                hashData.append(fieldName);
                hashData.append('=');
                hashData.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                // Build query
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII.toString()));
                query.append('=');
                query.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                if (itr.hasNext()) {
                    query.append('&');
                    hashData.append('&');
                }
            }
        }
        String queryUrl = query.toString();
        String vnp_SecureHash = VNPayConfig.hmacSHA512(vnPayConfig.getVNP_HASH_SECRET(), hashData.toString());
        queryUrl += "&vnp_SecureHash=" + vnp_SecureHash;
        String paymentUrl = vnPayConfig.getVNP_PAY_URL() + "?" + queryUrl;

        return VNPayPaymentResponse.builder()
                .code("00")
                .message("success")
                .data(paymentUrl)
                .build();
    }

    private String hashAllFields(Map<String, String> vnp_Params) throws UnsupportedEncodingException {
        List<String> fieldNames = new ArrayList(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        Iterator itr = fieldNames.iterator();
        while (itr.hasNext()) {
            String fieldName = (String) itr.next();
            String fieldValue = (String) vnp_Params.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                // Build hash data
                hashData.append(fieldName);
                hashData.append('=');
                hashData.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                // Build query
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII.toString()));
                query.append('=');
                query.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                if (itr.hasNext()) {
                    query.append('&');
                    hashData.append('&');
                }
            }
        }
        return VNPayConfig.hmacSHA512(vnPayConfig.getVNP_HASH_SECRET(), hashData.toString());
    }

    public Map<String, String> handleIPN(HttpServletRequest request) {

        try {

            /*  IPN URL: Record payment results from VNPAY
            Implementation steps:
            Check checksum
            Find transactions (vnp_TxnRef) in the database (checkOrderId)
            Check the payment status of transactions before updating (checkOrderStatus)
            Check the amount (vnp_Amount) of transactions before updating (checkAmount)
            Update results to Database
            Return recorded results to VNPAY
            */

            // ex:  	PaymnentStatus = 0; pending
            //              PaymnentStatus = 1; success
            //              PaymnentStatus = 2; Faile

            // Begin process return from VNPAY
            Map<String, String> fields = new HashMap<>();
            for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements(); ) {
                String fieldName = URLEncoder.encode(params.nextElement(), StandardCharsets.US_ASCII.toString());
                String fieldValue =
                        URLEncoder.encode(request.getParameter(fieldName), StandardCharsets.US_ASCII.toString());
                if ((fieldValue != null) && (fieldValue.length() > 0)) {
                    fields.put(fieldName, fieldValue);
                }
            }

            String vnp_SecureHash = request.getParameter("vnp_SecureHash");
            fields.remove("vnp_SecureHashType");
            fields.remove("vnp_SecureHash");

            // 2. Check checksum (Ensure hashAllFields is properly implemented to use your HASH_SECRET)
            String signValue = hashAllFields(fields);

            if (signValue.equals(vnp_SecureHash)) {

                boolean checkOrderId = true; // TODO: Query DB to check if vnp_TxnRef exists
                boolean checkAmount = true; // TODO: Check if vnp_Amount matches the DB order amount
                boolean checkOrderStatus = true; // TODO: Check if PaymentStatus == 0 (Pending)

                if (checkOrderId) {
                    if (checkAmount) {
                        if (checkOrderStatus) {
                            if ("00".equals(request.getParameter("vnp_ResponseCode"))) {
                                // TODO: Update PaymentStatus = 1 (Success) in your Database
                                System.out.println("Payment Success for Order: " + request.getParameter("vnp_TxnRef"));
                            } else {
                                // TODO: Update PaymentStatus = 2 (Failed) in your Database
                                System.out.println("Payment Failed for Order: " + request.getParameter("vnp_TxnRef"));
                            }
                            // 🎯 Spring Boot automatically converts this Map to {"RspCode":"00","Message":"Confirm
                            // Success"}
                            return Map.of("RspCode", "00", "Message", "Confirm Success");
                        } else {
                            return Map.of("RspCode", "02", "Message", "Order already confirmed");
                        }
                    } else {
                        return Map.of("RspCode", "04", "Message", "Invalid Amount");
                    }
                } else {
                    return Map.of("RspCode", "01", "Message", "Order not Found");
                }
            } else {
                return Map.of("RspCode", "97", "Message", "Invalid Checksum");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("RspCode", "99", "Message", "Unknown error");
        }
    }
}
