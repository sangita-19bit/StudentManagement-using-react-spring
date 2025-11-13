package com.example.osms.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    private BigDecimal amount;
    private String type; // PAYMENT or REFUND
    private LocalDateTime date = LocalDateTime.now();

    // ✅ Required no-arg constructor for Hibernate
    public Payment() {}

    // ✅ Custom constructor that FeeServiceImpl uses
    public Payment(Student student, BigDecimal amount, LocalDateTime date, String type) {
        this.student = student;
        this.amount = amount;
        this.date = date;
        this.type = type;
    }

    // --- Getters & Setters ---
    public Long getPaymentId() {
        return paymentId;
    }
    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
