package com.example.osms.service;

import java.math.BigDecimal;

public interface FeeService {
    void payFees(Long studentId, BigDecimal amount);
    void refundFees(Long studentId, BigDecimal amount);
}
